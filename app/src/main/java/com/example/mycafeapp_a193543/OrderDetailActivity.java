package com.example.mycafeapp_a193543;

import static com.example.mycafeapp_a193543.R.id.img_btn_call_order_act;

import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import java.text.DecimalFormat;

public class OrderDetailActivity extends AppCompatActivity implements View.OnClickListener {
    DecimalFormat df = new DecimalFormat("0.00");
    ImageButton imgBtnCall, imgBtnWeb, imgBtnEmail,imgBtnIns,imgBtnYoutube;
    TextView tvName, tvQuantity, tvQuantity2,tvQuantity3,tvQuantity4,tvQuantity5,tvQuantity6,tvPrice,tvPrice1,tvPrice2,tvPrice3,tvPrice4,tvPrice5,tvPrice6;
    String name;
    int quantity, quantity2,quantity3,quantity4,quantity5,quantity6;
    double price,price1,price2,price3,price4,price5,price6;

    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_detail);

        imgBtnCall = findViewById(img_btn_call_order_act);
        imgBtnWeb = findViewById(R.id.img_btn_web_order_act);
        imgBtnEmail = findViewById(R.id.img_btn_email_order_act);
        imgBtnIns = findViewById(R.id.img_btn_ins_order_act);
        imgBtnYoutube = findViewById(R.id.img_btn_youtube_order_act);
        tvName = findViewById(R.id.tv_name_order_act);
        tvQuantity = findViewById(R.id.tv_quantity_order_act);
        tvQuantity2 = findViewById(R.id.tv_quantity2_order_act);
        tvQuantity3 = findViewById(R.id.tv_quantity3_order_act);
        tvQuantity4 = findViewById(R.id.tv_quantity4_order_act);
        tvQuantity5 = findViewById(R.id.tv_quantity5_order_act);
        tvQuantity6 = findViewById(R.id.tv_quantity6_order_act);
        tvPrice = findViewById(R.id.tv_price_order_act);
        tvPrice1 = findViewById(R.id.tv_price1_order_act);
        tvPrice2 = findViewById(R.id.tv_price2_order_act);
        tvPrice3 = findViewById(R.id.tv_price3_order_act);
        tvPrice4 = findViewById(R.id.tv_price4_order_act);
        tvPrice5 = findViewById(R.id.tv_price5_order_act);
        tvPrice6 = findViewById(R.id.tv_price6_order_act);

        Intent intent = getIntent();
        quantity = intent.getIntExtra("quantity", 0);
        quantity2 = intent.getIntExtra("quantity2", 0);
        quantity3 = intent.getIntExtra("quantity3", 0);
        quantity4 = intent.getIntExtra("quantity4", 0);
        quantity5 = intent.getIntExtra("quantity5", 0);
        quantity6 = intent.getIntExtra("quantity6", 0);
        price = intent.getDoubleExtra("price",0.00);
        price1 = intent.getDoubleExtra("price1",0.00);
        price2 = intent.getDoubleExtra("price2",0.00);
        price3 = intent.getDoubleExtra("price3",0.00);
        price4 = intent.getDoubleExtra("price4",0.00);
        price5 = intent.getDoubleExtra("price5",0.00);
        price6 = intent.getDoubleExtra("price6",0.00);
        name = intent.getStringExtra("name");
        tvName.setText(name);
        tvQuantity.setText("x" + quantity);
        tvQuantity2.setText("x" + quantity2);
        tvQuantity3.setText("x" + quantity3);
        tvQuantity4.setText("x" + quantity4);
        tvQuantity5.setText("x" + quantity5);
        tvQuantity6.setText("x" + quantity6);
        tvPrice.setText("Total: RM"+df.format(price));
        tvPrice1.setText("RM"+df.format(price1));
        tvPrice2.setText("RM"+df.format(price2));
        tvPrice3.setText("RM"+df.format(price3));
        tvPrice4.setText("RM"+df.format(price4));
        tvPrice5.setText("RM"+df.format(price5));
        tvPrice6.setText("RM"+df.format(price6));

        imgBtnCall.setOnClickListener(this);
        imgBtnWeb.setOnClickListener(this);
        imgBtnEmail.setOnClickListener(this);
        imgBtnIns.setOnClickListener(this);
        imgBtnYoutube.setOnClickListener(this);
    }


    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.img_btn_call_order_act) {
            Intent callIntent = new Intent(Intent.ACTION_DIAL);
            callIntent.setData(Uri.parse("tel:012345678"));

            if (callIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(callIntent);
            } else {
                Toast.makeText(OrderDetailActivity.this, "Sorry, no app can handle this action and data", Toast.LENGTH_SHORT).show();
            }
        } else if (view.getId() == R.id.img_btn_web_order_act) {
            Uri webpage = Uri.parse("https://www.facebook.com/UniEatss");
            Intent webIntent = new Intent(Intent.ACTION_VIEW, webpage);
            if (webIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(webIntent);
            } else {
                Toast.makeText(OrderDetailActivity.this, "Sorry, no app can handle this action and data", Toast.LENGTH_SHORT).show();
            }

        } else if (view.getId() == R.id.img_btn_email_order_act) {
            Intent emailIntent = new Intent(Intent.ACTION_SEND);
            emailIntent.setType("text/plain");
            emailIntent.putExtra(Intent.EXTRA_SUBJECT, "YOUR order from MyCafeApp");
            emailIntent.putExtra(Intent.EXTRA_TEXT, "Email message: Information about order.");
            emailIntent.putExtra(Intent.EXTRA_EMAIL, new String[]{"mycafeapp@company.com"});
            if (emailIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(emailIntent);
            } else {
                Toast.makeText(OrderDetailActivity.this, "Sorry, no app can handle this action and data", Toast.LENGTH_SHORT).show();
            }
        } else if (view.getId() == R.id.img_btn_ins_order_act) {
            gotoUrl("https://instagram.com/mycafe193543?igshid=OGQ5ZDc2ODk2ZA==");
        }

         if (view.getId() == R.id.img_btn_youtube_order_act) {
            gotoUrl("https://youtu.be/XS3MwXDWi6I?si=dnv7pwwx-bw4tRvA");
        }

    }
        private void gotoUrl(String s){
        Uri uri = Uri.parse(s);
        startActivity(new Intent(Intent.ACTION_VIEW,uri));
        }

}
