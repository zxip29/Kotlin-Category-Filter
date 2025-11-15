package com.our.filtter__category

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.our.filtter__category.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var itmAdapter: itemAdapter
    private lateinit var catAdapter  : categoryAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        val categroyList = listOf(
            Category("All"),
            Category("Fruit"),
            Category("Drink"),
            Category("Vegetable"),

        )

        val itemList = listOf(
            item("Apple","Fruit"),
            item("Orange","Fruit"),
            item("Banana","Fruit"),
            item("pepsi","Drink"),
            item("Carrot","Vegetable"),

        )
        itmAdapter = itemAdapter(itemList)
        catAdapter = categoryAdapter(categroyList){it ->
            itmAdapter.filterByCategory(it)
        }
        binding.CategoryRec.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL,false)
        binding.CategoryRec.adapter = catAdapter

        binding.itemList.layoutManager = LinearLayoutManager(this)
        binding.itemList.adapter = itmAdapter
    }
}