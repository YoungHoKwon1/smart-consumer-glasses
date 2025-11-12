package com.example.webcrawling1;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.widget.TextView;


import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.select.Elements;

import java.io.IOException;

import java.io.IOException;

public class MainActivity extends AppCompatActivity {


        private String URL = "https://search.shopping.naver.com/catalog/5741707059?query=%ED%9B%84%EB%A0%8C%EC%B9%98%ED%8C%8C%EC%9D%B4%20%EB%A6%AC%EB%B7%B0&NaPm=ct%3Dkumvubug%7Cci%3D6469bfe378f1070c473350a2a4f3ca2d96a1c046%7Ctr%3Dslsl%7Csn%3D95694%7Chk%3D30fc381e73c2010d40c6260289d1d2adbb755a47";

        TextView textView, textStar, textTaste, textQuan, textLimD, textLowP;
        //Document doc = null;
        String string , sStar, sTaste, sQuan, sLimD, sLowP;


        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_main);

            textView = findViewById(R.id.textVIew1); //출력할 텍스트 상자
            textStar = findViewById(R.id.textStar);
            textTaste = findViewById(R.id.textTaste);
            textQuan = findViewById(R.id.textQuan);
            textLimD = findViewById(R.id.textLimD);
            textLowP = findViewById(R.id.textLowP);

            final Bundle bundle = new Bundle();



            new Thread(){
                @Override
                public void run() {
                    Document doc = null;
                    try {
                        doc = (Document) Jsoup.connect(URL).get();    //원하는 웹사이트 링크
                        string += doc.select(".reviewItems_title__39Z8H").text();                   //후기 긁어옴 id는 #    class는 .
                        sStar += doc.select(".top_grade__3jjdl").text();
                        sTaste += doc.select(".bestReview_text__1Ry2P").text();
                        sQuan += doc.select(".bestReview_text__1Ry2P").text();
                        sLowP += doc.select(".lowestPrice_num__3AlQ-").text();
                        sLimD += doc.select(".bestReview_text__1Ry2P").text();
                        bundle.putString("str1", string);                               //핸들러를 이용해서 Thread()에서 가져온 데이터를 메인 쓰레드에 보내준다.
                        bundle.putString("strS", sStar);
                        bundle.putString("strT", sTaste);
                        bundle.putString("strQ", sQuan);
                        bundle.putString("strLP", sLowP);
                        bundle.putString("strLD", sLimD);
                        Message msg = handler.obtainMessage();
                        msg.setData(bundle);
                        handler.sendMessage(msg);

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }.start();   //쓰레드 실행
        }

        Handler handler = new Handler(){
            @Override
            public void handleMessage(Message msg) {
                Bundle bundle = msg.getData();
                textView.setText(bundle.getString("str1"));                      //이런식으로 View를 메인 쓰레드에서 뿌려줘야한다.
                textStar.setText(bundle.getString("strS"));
                textTaste.setText(bundle.getString("strT"));
                textQuan.setText(bundle.getString("strQ"));
                textLowP.setText(bundle.getString("strLP"));
                textLimD.setText(bundle.getString("strLD"));
            }
        };






    }