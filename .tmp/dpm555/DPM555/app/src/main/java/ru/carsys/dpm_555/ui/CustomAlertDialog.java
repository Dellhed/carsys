package ru.carsys.dpm_555.ui;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import ru.carsys.dpm_555.R;

public class CustomAlertDialog {
    public Button pB_Ok;
    public Button pB_Cancel;
    AlertDialog alertDialog;

    public CustomAlertDialog(Context context, String Title, String Message, boolean ShowOk, String ButtonOkText, String ButtonCancelText) {

        final View DialogLayout = LayoutInflater.from(context).inflate(R.layout.activity_dialog, null);
        pB_Ok = DialogLayout.findViewById(R.id.pB_Ok);
        pB_Ok.setText(ButtonOkText);
        if(!ShowOk)
        {
            pB_Ok.setVisibility(View.GONE);
        }

        pB_Cancel = DialogLayout.findViewById(R.id.pB_Cancel);

        pB_Cancel.setText(ButtonCancelText);

        TextView tView_Title = DialogLayout.findViewById(R.id.tView_Title);
        tView_Title.setText(Title);

        TextView eText_Message = DialogLayout.findViewById(R.id.eText_Message);
        eText_Message.setText(Message);

        final AlertDialog.Builder builder = new AlertDialog.Builder(context,R.style.CustomAlertDialog);
        builder.setView(DialogLayout);
        alertDialog = builder.create();
        alertDialog.setCanceledOnTouchOutside(true);
    }

    public boolean isShow()
    {
        return alertDialog.isShowing();
    }

    public void show()
    {
        alertDialog.show();
    }

    public void dismiss()
    {
        alertDialog.dismiss();
    }
}
