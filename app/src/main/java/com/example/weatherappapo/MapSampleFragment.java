package com.example.weatherappapo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

public class MapSampleFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        // 1. Crie a View (o retângulo cinza)
        View v = new View(getContext());
        v.setBackgroundColor(0xFFE0E0E0); // Cor cinza claro

        // 2. Crie os Parâmetros de Layout (a solução para o erro)
        // Isso define a largura e a altura da View para preencher todo o espaço disponível.
        ViewGroup.LayoutParams params = new ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,  // Isto é o mesmo que layout_width="match_parent"
                ViewGroup.LayoutParams.MATCH_PARENT   // Isto é o mesmo que layout_height="match_parent"
        );

        // 3. Aplique os parâmetros à View
        v.setLayoutParams(params);

        // 4. Retorne a View, agora com as dimensões definidas
        return v;
    }
}
