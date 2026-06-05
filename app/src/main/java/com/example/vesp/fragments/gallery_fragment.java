package com.example.vesp.fragments;

import android.content.Intent;
import android.media.Image;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.constants.ScaleTypes;
import com.denzcoskun.imageslider.models.SlideModel;
import com.example.vesp.ClickedItemActivity;
import com.example.vesp.ImageAdapter;
import com.example.vesp.MainActivity;
import com.example.vesp.R;

import java.util.ArrayList;
import java.util.List;


public class gallery_fragment extends Fragment {

    GridView gridView, gridViewAnvesh, gridViewSpurhti,EsportsGrid;

//    public Integer[] EsportArray={
//            R.drawable.ind1,
//            R.drawable.ind2,
//    };

    public Integer[] ImgArray = {
            R.drawable.ind1,
            R.drawable.ind2
    };

    public Integer[] AnveshArray = {

            R.drawable.img1,R.drawable.tech3
    };

    public Integer[] SpurhtiArray = {
            R.drawable.rangoli1,R.drawable.rangoli4
    };

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_gallery_fragment, container, false);
        List<SlideModel> slideModels = new ArrayList<>();
        ImageSlider is = view.findViewById(R.id.slider);
        slideModels.add(new SlideModel(R.drawable.slide0,ScaleTypes.CENTER_CROP));
        slideModels.add(new SlideModel(R.drawable.tech5, ScaleTypes.CENTER_CROP));
        slideModels.add(new SlideModel(R.drawable.slide1,ScaleTypes.FIT));
        slideModels.add(new SlideModel(R.drawable.slide2,ScaleTypes.CENTER_CROP));
        slideModels.add(new SlideModel(R.drawable.slide4,ScaleTypes.CENTER_CROP));

        is.setImageList(slideModels, ScaleTypes.FIT);

        //Anvesh Grid
        gridViewAnvesh = view.findViewById(R.id.AnveshGrid);
        gridViewAnvesh.setAdapter(new ImageAdapter(requireActivity(),AnveshArray));
        gridViewAnvesh.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                int selectedImage = AnveshArray[i];
                startActivity(new Intent(gallery_fragment.this.getActivity(),ClickedItemActivity.class).putExtra("image",selectedImage));
            }
        });


        //Spurhti Grid
        gridViewSpurhti = view.findViewById(R.id.SpurhtiGrid);
        gridViewSpurhti.setAdapter(new ImageAdapter(requireActivity(),SpurhtiArray));
        gridViewSpurhti.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                int selectedImage = SpurhtiArray[i];

                startActivity(new Intent(gallery_fragment.this.getActivity(),ClickedItemActivity.class).putExtra("image",selectedImage));
            }
        });


        //CSI Grid
        gridView = view.findViewById(R.id.CSIGrid);
        gridView.setAdapter(new ImageAdapter(requireActivity(),ImgArray));
        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                int selectedImage = ImgArray[i];
                startActivity(new Intent(gallery_fragment.this.getActivity(),ClickedItemActivity.class).putExtra("image",selectedImage));
            }
        });

//        gridView = view.findViewById(R.id.EsportsGrid);
//        gridView.setAdapter(new ImageAdapter(requireActivity(),EsportArray));
//        gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
//            @Override
//            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
//                int selectedImage = EsportArray[i];
//                startActivity(new Intent(gallery_fragment.this.getActivity(),ClickedItemActivity.class).putExtra("image",selectedImage));
//            }
//        });

        return view;
    }
}