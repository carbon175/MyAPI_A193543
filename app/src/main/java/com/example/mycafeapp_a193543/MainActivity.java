package com.example.mycafeapp_a193543;

import androidx.appcompat.app.AppCompatActivity;

import java.text.DecimalFormat;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    DecimalFormat df = new DecimalFormat("0.00");
    Button btnAdd, btnMinus, btnAdd2,btnMinus2,btnAdd3, btnMinus3,btnAdd4, btnMinus4,btnAdd5, btnMinus5,btnAdd6, btnMinus6,btnCheckOut,Clear;
    TextView tvQuantity,tvQuantity2,tvQuantity3,tvQuantity4,tvQuantity5,tvQuantity6,tvPrice;
    EditText etName;
    int quantity,quantity2,quantity3,quantity4,quantity5,quantity6;
    double price,price1,price2,price3,price4,price5,price6;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Clear = findViewById(R.id.clear);
        btnAdd = findViewById(R.id.btn_add);
        btnMinus = findViewById(R.id.btn_minus);
        btnAdd2 = findViewById(R.id.btn_add2);
        btnMinus2 = findViewById(R.id.btn_minus2);
        btnAdd3 = findViewById(R.id.btn_add3);
        btnMinus3 = findViewById(R.id.btn_minus3);
        btnAdd4 = findViewById(R.id.btn_add4);
        btnMinus4 = findViewById(R.id.btn_minus4);
        btnAdd5 = findViewById(R.id.btn_add5);
        btnMinus5 = findViewById(R.id.btn_minus5);
        btnAdd6 = findViewById(R.id.btn_add6);
        btnMinus6 = findViewById(R.id.btn_minus6);
        btnCheckOut = findViewById(R.id.btn_checkout);
        tvQuantity = findViewById(R.id.tv_quantity);
        tvQuantity2 = findViewById(R.id.tv_quantity2);
        tvQuantity3 = findViewById(R.id.tv_quantity3);
        tvQuantity4 = findViewById(R.id.tv_quantity4);
        tvQuantity5 = findViewById(R.id.tv_quantity5);
        tvQuantity6 = findViewById(R.id.tv_quantity6);
        tvPrice = findViewById(R.id.tv_total_price);

        etName = findViewById(R.id.et_name);

        quantity = 0;
        quantity2 = 0;
        quantity3 = 0;
        quantity4= 0;
        quantity5 = 0;
        quantity6 = 0;
        price=0.00;

        Clear.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                quantity = 0;
                quantity2 = 0;
                quantity3 = 0;
                quantity4= 0;
                quantity5 = 0;
                quantity6 = 0;
                price=0.00;
                price1=0.00;
                price2=0.00;
                price3=0.00;
                price4=0.00;
                price5=0.00;
                price6=0.00;
                tvQuantity.setText("0");
                tvQuantity2.setText("0");
                tvQuantity3.setText("0");
                tvQuantity4.setText("0");
                tvQuantity5.setText("0");
                tvQuantity6.setText("0");
                tvPrice.setText("0.00");

            }
        });
        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                quantity++;
                if (quantity >= 0) {
                    tvQuantity.setText("" + quantity);
                }
                else
                    tvQuantity.setText("0");
                if(quantity>0) {
                    price += 10;
                    price1+=10;
                    tvPrice.setText("" + df.format(price));
                }
            }
        });

        btnMinus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                quantity--;
                if (quantity >= 0 ) {
                    tvQuantity.setText("" + quantity);
                    price -= 10;
                    price1-=10;
                    tvPrice.setText("" + df.format(price));
                }
                else {
                    tvQuantity.setText("0");
                    quantity=0;
                }
            }
        });

        btnAdd2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                quantity2++;
                if (quantity2 >= 0) {
                    tvQuantity2.setText("" + quantity2);
                }
                else
                    tvQuantity2.setText("0");
                if(quantity2<0){
                    tvQuantity2.setText("0");
                }
                if(quantity2>0) {
                    price += 10;
                    price2+=10;
                    tvPrice.setText("" + df.format(price));
                }
            }
        });

        btnMinus2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                quantity2--;
                if (quantity2 >= 0) {
                    tvQuantity2.setText("" + quantity2);
                    price -= 10;
                    price2-=10;
                    tvPrice.setText("" + df.format(price));
                }
                else {
                    tvQuantity2.setText("0");
                    quantity2=0;
                }
            }
        });
        btnAdd3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                quantity3++;
                if (quantity3 >= 0) {
                    tvQuantity3.setText("" + quantity3);
                }
                else
                    tvQuantity3.setText("0");
                if(quantity3>0) {
                    price += 5;
                    price3+=5;
                    tvPrice.setText("" + df.format(price));
                }
            }
        });

        btnMinus3.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                quantity3--;
                if (quantity3 >= 0) {
                    tvQuantity3.setText("" + quantity3);
                    price -= 5;
                    price3-=5;
                    tvPrice.setText("" + df.format(price));
                }
                else {
                    tvQuantity3.setText("0");
                    quantity3=0;
                }
            }
        });
        btnAdd4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                quantity4++;
                if (quantity4 >= 0) {
                    tvQuantity4.setText("" + quantity4);
                }
                else
                    tvQuantity4.setText("0");
                if(quantity4>0) {
                    price += 6.50;
                    price4+=6.50;
                    tvPrice.setText("" + df.format(price));
                }
            }
        });

        btnMinus4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                quantity4--;
                if (quantity4 >= 0) {
                    tvQuantity4.setText("" + quantity4);
                    price -= 6.50;
                    price4-=6.50;
                    tvPrice.setText("" + df.format(price));
                }
                else {
                    tvQuantity4.setText("0");
                    quantity4=0;
                }
            }
        });
        btnAdd5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                quantity5++;
                if (quantity5 >= 0) {
                    tvQuantity5.setText("" + quantity5);
                }
                else
                    tvQuantity5.setText("0");
                if(quantity5>0) {
                    price += 7;
                    price5+=7;
                    tvPrice.setText("" + df.format(price));
                }
            }
        });

        btnMinus5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                quantity5--;
                if (quantity5 >= 0) {
                    tvQuantity5.setText("" + quantity5);
                    price -= 7;
                    price5-=7;
                    tvPrice.setText("" +df.format(price));
                }
                else {
                    tvQuantity5.setText("0");
                    quantity5=0;
                }
            }
        });
        btnAdd6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                quantity6++;
                if (quantity6 >= 0) {
                    tvQuantity6.setText("" + quantity6);
                }
                else
                    tvQuantity6.setText("0");
                if(quantity6>0) {
                    price += 20;
                    price6+=20;
                    tvPrice.setText("" + df.format(price));
                }
            }
        });

        btnMinus6.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                quantity6--;
                if (quantity6 >= 0) {
                    tvQuantity6.setText("" + quantity6);
                    price -= 20;
                    price6-=20;
                    tvPrice.setText("" + df.format(price));

                } else {
                    tvQuantity6.setText("0");
                    quantity6=0;
                }


                if (quantity < 0) {
                    quantity=0;
                }
                if (quantity2 <= 0) {
                    quantity2 = 0;
                }
                if (quantity3 < 0) {
                    quantity3=0;
                }
                if (quantity4 < 0) {
                    quantity4=0;
                }
                if (quantity5 <= 0) {
                    quantity5 = 0;
                }
                if (quantity6 < 0) {
                    quantity6=0;
                }
            }

        });

        btnCheckOut.setOnClickListener(new View.OnClickListener() {
            String name;

            @Override
            public void onClick(View view) {
                name = etName.getText().toString();

                if(quantity>0 || quantity2>0 ||quantity3>0 ||quantity4>0 ||quantity5>0 ||quantity6>0 ) {
                    Toast.makeText(MainActivity.this, "Thank you " + name + "! The total amount you need to pay is: RM"+ df.format(price) , Toast.LENGTH_SHORT).show();
                }


                Intent intent = new Intent(MainActivity.this,OrderDetailActivity.class);
                intent.putExtra("quantity",quantity);
                intent.putExtra("quantity2",quantity2);
                intent.putExtra("quantity3",quantity3);
                intent.putExtra("quantity4",quantity4);
                intent.putExtra("quantity5",quantity5);
                intent.putExtra("quantity6",quantity6);
                intent.putExtra("price",price);
                intent.putExtra("price1",price1);
                intent.putExtra("price2",price2);
                intent.putExtra("price3",price3);
                intent.putExtra("price4",price4);
                intent.putExtra("price5",price5);
                intent.putExtra("price6",price6);
                intent.putExtra("name",name);

                startActivity(intent);
            }
        });

    }
}
