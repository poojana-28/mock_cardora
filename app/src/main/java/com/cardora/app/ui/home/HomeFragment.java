package com.cardora.app.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.cardora.app.CardoraApp;
import com.cardora.app.R;
import com.cardora.app.data.model.CardItem;
import com.cardora.app.data.repository.CardRepository;
import com.cardora.app.databinding.FragmentHomeBinding;
import com.cardora.app.ui.main.MainViewModel;

/**
 * Initial landing screen demonstrating ViewBinding, Material 3 XML layout,
 * and ViewModel + Repository data flow.
 */
public class HomeFragment extends Fragment {

    private FragmentHomeBinding binding;
    private MainViewModel viewModel;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        binding = FragmentHomeBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        CardRepository repository = ((CardoraApp) requireActivity().getApplication()).getCardRepository();
        viewModel = new ViewModelProvider(requireActivity(), new ViewModelProvider.Factory() {
            @NonNull
            @Override
            @SuppressWarnings("unchecked")
            public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
                if (modelClass.isAssignableFrom(MainViewModel.class)) {
                    return (T) new MainViewModel(repository);
                }
                throw new IllegalArgumentException("Unknown ViewModel class: " + modelClass.getName());
            }
        }).get(MainViewModel.class);

        viewModel.getCards().observe(getViewLifecycleOwner(), cards -> {
            if (cards != null && !cards.isEmpty()) {
                CardItem featured = cards.get(0);
                binding.cardTitle.setText(featured.getTitle());
                binding.cardSubtitle.setText(featured.getSubtitle());
                binding.cardCategory.setText(featured.getCategory());
                binding.cardCountText.setText(
                        getResources().getQuantityString(R.plurals.card_count_summary, cards.size(), cards.size())
                );
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
