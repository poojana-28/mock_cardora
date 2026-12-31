package com.cardora.app.ui.learn;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.cardora.app.R;
import com.cardora.app.core.base.BaseFragment;
import com.cardora.app.core.constants.AppConstants;
import com.cardora.app.data.local.CulturalArticlesData;
import com.cardora.app.data.model.CulturalArticle;
import com.cardora.app.databinding.DialogArticleReaderBinding;
import com.cardora.app.databinding.FragmentLearnBinding;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.List;

/**
 * Learn section displaying offline cultural articles, interesting facts,
 * and educational materials organized by country/region and topic.
 */
public class LearnFragment extends BaseFragment {

    private static final String KEY_COUNTRY_FILTER = "state_learn_country";
    private static final String KEY_TOPIC_FILTER = "state_learn_topic";

    private FragmentLearnBinding binding;
    private CulturalArticleAdapter adapter;
    private String selectedCountry = AppConstants.CATEGORY_ALL;
    private String selectedTopic = CulturalArticlesData.TOPIC_ALL;

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        binding = FragmentLearnBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        if (savedInstanceState != null) {
            selectedCountry = savedInstanceState.getString(KEY_COUNTRY_FILTER, AppConstants.CATEGORY_ALL);
            selectedTopic = savedInstanceState.getString(KEY_TOPIC_FILTER, CulturalArticlesData.TOPIC_ALL);
        }

        adapter = new CulturalArticleAdapter(this::openArticleReader);
        binding.learnArticlesRecycler.setLayoutManager(new LinearLayoutManager(requireContext()));
        binding.learnArticlesRecycler.setAdapter(adapter);

        setupFilters();
        renderArticles();
    }

    private void setupFilters() {
        binding.learnCountryGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            String country = AppConstants.CATEGORY_ALL;
            if (checkedIds.contains(R.id.learn_country_indian)) {
                country = getString(R.string.filter_indian);
            } else if (checkedIds.contains(R.id.learn_country_japanese)) {
                country = getString(R.string.filter_japanese);
            } else if (checkedIds.contains(R.id.learn_country_chinese)) {
                country = getString(R.string.filter_chinese);
            } else if (checkedIds.contains(R.id.learn_country_african)) {
                country = getString(R.string.filter_african);
            } else if (checkedIds.contains(R.id.learn_country_european)) {
                country = getString(R.string.filter_european);
            } else if (checkedIds.contains(R.id.learn_country_american)) {
                country = getString(R.string.filter_american);
            }
            if (!country.equalsIgnoreCase(selectedCountry)) {
                selectedCountry = country;
                renderArticles();
            }
        });

        binding.learnTopicGroup.setOnCheckedStateChangeListener((group, checkedIds) -> {
            String topic = CulturalArticlesData.TOPIC_ALL;
            if (checkedIds.contains(R.id.learn_topic_festivals)) {
                topic = CulturalArticlesData.TOPIC_FESTIVALS;
            } else if (checkedIds.contains(R.id.learn_topic_food)) {
                topic = CulturalArticlesData.TOPIC_FOOD;
            } else if (checkedIds.contains(R.id.learn_topic_clothing)) {
                topic = CulturalArticlesData.TOPIC_CLOTHING;
            } else if (checkedIds.contains(R.id.learn_topic_art)) {
                topic = CulturalArticlesData.TOPIC_ART;
            } else if (checkedIds.contains(R.id.learn_topic_heritage)) {
                topic = CulturalArticlesData.TOPIC_HERITAGE;
            }
            if (!topic.equalsIgnoreCase(selectedTopic)) {
                selectedTopic = topic;
                renderArticles();
            }
        });

        binding.btnLearnResetFilters.setOnClickListener(v -> {
            selectedCountry = AppConstants.CATEGORY_ALL;
            selectedTopic = CulturalArticlesData.TOPIC_ALL;
            binding.learnCountryAll.setChecked(true);
            binding.learnTopicAll.setChecked(true);
            renderArticles();
        });
    }

    private void renderArticles() {
        List<CulturalArticle> articles = CulturalArticlesData.filterArticles(selectedCountry, selectedTopic);
        adapter.submitList(articles);

        int count = articles.size();
        binding.learnArticleCount.setText(
                getResources().getQuantityString(R.plurals.article_count_summary, count, count)
        );
        boolean isEmpty = articles.isEmpty();
        binding.learnArticlesRecycler.setVisibility(isEmpty ? View.GONE : View.VISIBLE);
        binding.learnEmptyContainer.setVisibility(isEmpty ? View.VISIBLE : View.GONE);
    }

    private void openArticleReader(@NonNull CulturalArticle article) {
        DialogArticleReaderBinding readerBinding = DialogArticleReaderBinding.inflate(getLayoutInflater());
        readerBinding.readerMeta.setText(getString(
                R.string.learn_reader_meta,
                article.getCountry(),
                article.getTopic(),
                article.getReadTimeMinutes()
        ));
        readerBinding.readerTitle.setText(article.getTitle());
        readerBinding.readerBody.setText(article.getBody());
        readerBinding.readerFact.setText(article.getInterestingFact());

        new MaterialAlertDialogBuilder(requireContext())
                .setView(readerBinding.getRoot())
                .setPositiveButton(R.string.learn_close, null)
                .show();
    }

    @Override
    public void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(KEY_COUNTRY_FILTER, selectedCountry);
        outState.putString(KEY_TOPIC_FILTER, selectedTopic);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
