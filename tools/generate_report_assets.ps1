$ErrorActionPreference = 'Stop'

function Get-AndroidAttr([System.Xml.XmlElement]$node, [string]$name) {
  return $node.GetAttribute($name, 'http://schemas.android.com/apk/res/android')
}

function Convert-AndroidColor([string]$color) {
  if ([string]::IsNullOrWhiteSpace($color)) { return 'none' }
  $value = $color.Trim()
  if ($value -eq '#00000000') { return 'none' }
  if ($value -match '^#[0-9A-Fa-f]{8}$') {
    $alpha = [Convert]::ToInt32($value.Substring(1, 2), 16)
    $rgb = '#' + $value.Substring(3)
    if ($alpha -eq 255) { return $rgb }
    $opacity = [math]::Round($alpha / 255, 4)
    return "$rgb;$opacity"
  }
  return $value
}

function Add-SvgAttr(
  [System.Collections.Generic.List[string]]$attrs,
  [string]$name,
  [string]$value
) {
  if (-not [string]::IsNullOrWhiteSpace($value)) {
    $attrs.Add(($name + '="' + $value + '"')) | Out-Null
  }
}

function Export-VectorToSvg([string]$sourcePath, [string]$destPath) {
  [xml]$xml = Get-Content -Path $sourcePath -Raw -Encoding UTF8
  $vector = $xml.vector
  $viewBoxWidth = Get-AndroidAttr $vector 'viewportWidth'
  $viewBoxHeight = Get-AndroidAttr $vector 'viewportHeight'
  $lines = [System.Collections.Generic.List[string]]::new()
  $lines.Add('<svg xmlns="http://www.w3.org/2000/svg" viewBox="0 0 ' + $viewBoxWidth + ' ' + $viewBoxHeight + '">') | Out-Null

  foreach ($node in $vector.ChildNodes) {
    if ($node.NodeType -ne [System.Xml.XmlNodeType]::Element -or $node.Name -ne 'path') {
      continue
    }

    $attrs = [System.Collections.Generic.List[string]]::new()
    $pathData = Get-AndroidAttr $node 'pathData'
    if ([string]::IsNullOrWhiteSpace($pathData)) {
      continue
    }

    Add-SvgAttr $attrs 'd' $pathData

    $fill = Convert-AndroidColor (Get-AndroidAttr $node 'fillColor')
    $stroke = Convert-AndroidColor (Get-AndroidAttr $node 'strokeColor')

    if ($fill -like '*;*') {
      $parts = $fill.Split(';')
      Add-SvgAttr $attrs 'fill' $parts[0]
      Add-SvgAttr $attrs 'fill-opacity' $parts[1]
    } else {
      Add-SvgAttr $attrs 'fill' $fill
    }

    if ($stroke -like '*;*') {
      $parts = $stroke.Split(';')
      Add-SvgAttr $attrs 'stroke' $parts[0]
      Add-SvgAttr $attrs 'stroke-opacity' $parts[1]
    } else {
      Add-SvgAttr $attrs 'stroke' $stroke
    }

    Add-SvgAttr $attrs 'stroke-width' (Get-AndroidAttr $node 'strokeWidth')
    Add-SvgAttr $attrs 'stroke-linecap' (Get-AndroidAttr $node 'strokeLineCap')
    Add-SvgAttr $attrs 'stroke-linejoin' (Get-AndroidAttr $node 'strokeLineJoin')

    $fillType = Get-AndroidAttr $node 'fillType'
    if ($fillType -eq 'evenOdd') {
      Add-SvgAttr $attrs 'fill-rule' 'evenodd'
    }

    $lines.Add('  <path ' + ($attrs -join ' ') + '/>') | Out-Null
  }

  $lines.Add('</svg>') | Out-Null
  Set-Content -Path $destPath -Value ($lines -join "`n") -Encoding UTF8
}

function Load-StringsMap([string]$path) {
  [xml]$xml = Get-Content -Path $path -Raw -Encoding UTF8
  $map = @{}
  foreach ($node in $xml.resources.string) {
    $map[$node.name] = [string]$node.'#text'
  }
  return $map
}

$drawableDir = 'D:\DPM555\app\src\main\res\drawable'
$destDir = 'assets\report_schemes'
New-Item -ItemType Directory -Force -Path $destDir | Out-Null

$drawables = @(
  'suv', 'minivan', 'microvan', 'sedan', 'coupe', 'hatchback',
  'liftback', 'station_wagon', 'pickup_4_doors', 'pickup_2_doors',
  'van', 'cabriolet',
  'suv_pr', 'minivan_pr', 'microvan_pr', 'sedan_pr', 'coupe_pr',
  'hatchback_pr', 'liftback_pr', 'station_wagon_pr',
  'pickup_4_doors_pr', 'pickup_2_doors_pr', 'van_pr', 'cabriolet_pr'
)

foreach ($name in $drawables) {
  Export-VectorToSvg `
    -sourcePath (Join-Path $drawableDir ($name + '.xml')) `
    -destPath (Join-Path $destDir ($name + '.svg'))
}

$ruMap = Load-StringsMap 'D:\DPM555\app\src\main\res\values-b+ru\strings.xml'
$enMap = Load-StringsMap 'D:\DPM555\app\src\main\res\values\strings.xml'
$jsonPath = 'assets\data\report_body_templates.json'
$data = Get-Content -Path $jsonPath -Raw -Encoding UTF8 | ConvertFrom-Json

foreach ($body in $data) {
  if ($ruMap.ContainsKey($body.bodyKey)) { $body.bodyLabelRu = $ruMap[$body.bodyKey] }
  if ($enMap.ContainsKey($body.bodyKey)) { $body.bodyLabelEn = $enMap[$body.bodyKey] }

  foreach ($part in $body.parts) {
    if ($ruMap.ContainsKey($part.nameKey)) { $part.labelRu = $ruMap[$part.nameKey] }
    if ($enMap.ContainsKey($part.nameKey)) { $part.labelEn = $enMap[$part.nameKey] }
  }
}

$data | ConvertTo-Json -Depth 100 | Set-Content -Path $jsonPath -Encoding UTF8
