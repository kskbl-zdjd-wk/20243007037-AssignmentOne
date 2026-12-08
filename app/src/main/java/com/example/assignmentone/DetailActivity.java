package com.example.assignmentone;

import android.content.res.Resources;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DetailActivity extends AppCompatActivity {

    public static final String EXTRA_TOPIC_INDEX = "topicIndex";
    private static final int DEFAULT_TOPIC_INDEX = 0;
    private static final String DRAWABLE_RESOURCE_TYPE = "drawable";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_detail);

        applySystemBarInsets();
        int topicIndex = getIntent().getIntExtra(EXTRA_TOPIC_INDEX, DEFAULT_TOPIC_INDEX);
        bindTopicDetails(topicIndex);
    }

    /**
     * Keeps the content clear of the status and navigation bars.
     */
    private void applySystemBarInsets() {
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.detailRoot), (view, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    /**
     * Loads the title, body, and icon for the selected topic from resources.
     */
    private void bindTopicDetails(int topicIndex) {
        Resources resources = getResources();
        String[] titles = resources.getStringArray(R.array.string_array_titles);
        String[] contents = resources.getStringArray(R.array.string_array_content);
        String[] imageNames = resources.getStringArray(R.array.string_array_images);

        TextView detailTitle = findViewById(R.id.detailTitle);
        TextView detailContentTitle = findViewById(R.id.detailContentTitle);
        TextView detailContent = findViewById(R.id.detailContent);
        ImageView detailIcon = findViewById(R.id.detailIcon);

        detailTitle.setText(titles[topicIndex]);
        detailContentTitle.setText(titles[topicIndex]);
        detailContent.setText(contents[topicIndex]);

        String imageName = imageNames[topicIndex].trim();
        int imageResourceId = resources.getIdentifier(
                imageName,
                DRAWABLE_RESOURCE_TYPE,
                getPackageName()
        );
        detailIcon.setImageResource(imageResourceId);
        detailIcon.setContentDescription(titles[topicIndex]);
    }
}
