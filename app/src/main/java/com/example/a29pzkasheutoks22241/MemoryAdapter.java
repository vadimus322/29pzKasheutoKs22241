package com.example.a29pzkasheutoks22241;

import android.content.Context;
import android.os.Handler;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.Toast;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.ArrayList;

public class MemoryAdapter extends BaseAdapter {
    private Context context;
    private List<Integer> cardImages;
    private int[] cardStates; // 0 - закрыта, 1 - открыта, 2 - угадана
    private int firstSelected = -1;
    private int secondSelected = -1;

    public MemoryAdapter(Context context, int[] images) {
        this.context = context;

        // Преобразуем массив в список и перемешиваем
        this.cardImages = new ArrayList<>();
        for (int image : images) {
            cardImages.add(image);
        }
        Collections.shuffle(cardImages);

        this.cardStates = new int[images.length];
        Arrays.fill(cardStates, 0);
    }

    @Override
    public int getCount() {
        return cardImages.size();
    }

    @Override
    public Object getItem(int position) {
        return cardImages.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ImageView imageView;

        if (convertView == null) {
            imageView = new ImageView(context);
            imageView.setLayoutParams(new GridView.LayoutParams(150, 150));
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            imageView = (ImageView) convertView;
        }

        // Показываем картинку или рубашку
        if (cardStates[position] == 0) {
            // Карта закрыта - показываем рубашку
            imageView.setImageResource(R.drawable.card_back);
        } else {
            // Карта открыта - показываем изображение
            imageView.setImageResource(cardImages.get(position));
        }

        return imageView;
    }

    public void cardClicked(int position) {
        // Если карта уже открыта или угадана, или уже выбрано 2 карты - игнорируем
        if (cardStates[position] != 0 || (firstSelected != -1 && secondSelected != -1)) {
            return;
        }

        // Открываем карту
        cardStates[position] = 1;
        notifyDataSetChanged();

        if (firstSelected == -1) {
            firstSelected = position;
        } else {
            secondSelected = position;
            checkForMatch();
        }
    }

    private void checkForMatch() {
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                if (cardImages.get(firstSelected).equals(cardImages.get(secondSelected))) {
                    // Карты совпали - помечаем как угаданные
                    cardStates[firstSelected] = 2;
                    cardStates[secondSelected] = 2;
                    checkGameOver();
                } else {
                    // Карты не совпали - закрываем обратно
                    cardStates[firstSelected] = 0;
                    cardStates[secondSelected] = 0;
                }

                firstSelected = -1;
                secondSelected = -1;
                notifyDataSetChanged();
            }
        }, 1000);
    }

    private void checkGameOver() {
        for (int state : cardStates) {
            if (state != 2) {
                return;
            }
        }
        // Все карты угаданы
        Toast.makeText(context, "Поздравляем! Вы выиграли!", Toast.LENGTH_LONG).show();
    }
}
