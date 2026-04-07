package ru.carsys.dpm_555;

import android.content.Intent;
import android.os.Bundle;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;

import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;

import java.util.List;

import ru.carsys.dpm_555.DataBase.Report;
import ru.carsys.dpm_555.ui.ArchiveListAdapter;

public class ArchiveFragment extends Fragment {


    Report report;
    ArchiveListAdapter archiveListAdapter;
    List<Report> ListReport;
    ConstraintLayout cLayout_Message;
    private String TAG = "ArchiveFragment";

    public ArchiveFragment() {
        // Required empty public constructor
    }

    public static ArchiveFragment newInstance(String param1, String param2) {
        ArchiveFragment fragment = new ArchiveFragment();
        Bundle args = new Bundle();
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }
    ListView List_Archive;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_archive, container, false);

        cLayout_Message = view.findViewById(R.id.cLayout_Message);
        List_Archive = view.findViewById(R.id.lView_ListArchive);
        report = new Report(getContext());

        ListReportUpdate();

        List_Archive.setOnItemClickListener(new AdapterView.OnItemClickListener()
        {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                Intent intent = new Intent(getContext(), ReportActivity.class);
                intent.putExtra("report_id", archiveListAdapter.getItemId(position));
                startActivityForResult(intent, 99);
                //startActivity(intent);
            }
        });
        return view;
    }
    public void ListReportUpdate()
    {
        String Query = "SELECT * FROM " + Report.TABLE_NAME + " ORDER BY " + Report.ID + " DESC";
        ListReport = report.readItemsQuery(Query);
        archiveListAdapter = new ArchiveListAdapter(this.getContext(), ListReport);
        List_Archive.setAdapter(archiveListAdapter);
        if(archiveListAdapter.getCount() == 0)
        {
            cLayout_Message.setVisibility(View.VISIBLE);
        }
        else
        {
            cLayout_Message.setVisibility(View.GONE);
        }
    }
    public void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        //Log.d(TAG, " . onActivityResult, requestCode: " + requestCode);
        ListReportUpdate();
    }
}