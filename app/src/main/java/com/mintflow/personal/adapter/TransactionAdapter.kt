package com.mintflow.personal.adapter

import android.annotation.SuppressLint
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.mintflow.personal.R
import com.mintflow.personal.activity.TransactionDetailsActivity
import com.mintflow.personal.data.PrefsHelper
import com.mintflow.personal.model.Transaction
import java.text.SimpleDateFormat
import java.util.Locale

class TransactionAdapter(
    private val transactions: List<Transaction>,
    private val context: Context
) :
    RecyclerView.Adapter<TransactionAdapter.TransactionVH>() {

    private val iconMap = HashMap<String, Int>()
    private val iconColorMap = HashMap<String, Int>()
    private val bgColorMap = HashMap<String, Int>()

    init {
        iconMap["Food"] = R.drawable.food
        iconMap["Transport"] = R.drawable.transport
        iconMap["Bills"] = R.drawable.bills
        iconMap["Entertainment"] = R.drawable.entertainment
        iconMap["Housing"] = R.drawable.housing
        iconMap["Shopping"] = R.drawable.shopping
        iconMap["Health"] = R.drawable.personal_care
        iconMap["Education"] = R.drawable.education
        iconMap["Personal Care"] = R.drawable.health
        iconMap["Salary"] = R.drawable.sallary
        iconMap["Savings"] = R.drawable.savings
        iconMap["Travel"] = R.drawable.travel
        iconMap["Gifts"] = R.drawable.gifts
        iconMap["Pets"] = R.drawable.pets
        iconMap["Debt Payment"] = R.drawable.debt
        iconMap["Subscription"] = R.drawable.subscription

        iconColorMap["Food"] = R.color.food_icon
        iconColorMap["Transport"] = R.color.transport_icon
        iconColorMap["Bills"] = R.color.bills_icon
        iconColorMap["Entertainment"] = R.color.enter_icon
        iconColorMap["Housing"] = R.color.house_icon
        iconColorMap["Shopping"] = R.color.shopping_icon
        iconColorMap["Health"] = R.color.health_icon
        iconColorMap["Education"] = R.color.education_icon
        iconColorMap["Personal Care"] = R.color.personal_icon
        iconColorMap["Salary"] = R.color.work_icon
        iconColorMap["Savings"] = R.color.savings_icon
        iconColorMap["Travel"] = R.color.travel_icon
        iconColorMap["Gifts"] = R.color.gift_icon
        iconColorMap["Pets"] = R.color.pets_icon
        iconColorMap["Debt Payment"] = R.color.debt_icon
        iconColorMap["Subscription"] = R.color.subscription_icon

        bgColorMap["Food"] = R.color.food_bg
        bgColorMap["Transport"] = R.color.transport_bg
        bgColorMap["Bills"] = R.color.bills_bg
        bgColorMap["Entertainment"] = R.color.enter_bg
        bgColorMap["Housing"] = R.color.house_bg
        bgColorMap["Shopping"] = R.color.shopping_bg
        bgColorMap["Health"] = R.color.health_bg
        bgColorMap["Education"] = R.color.education_bg
        bgColorMap["Personal Care"] = R.color.personal_bg
        bgColorMap["Salary"] = R.color.work_bg
        bgColorMap["Savings"] = R.color.savings_bg
        bgColorMap["Travel"] = R.color.travel_bg
        bgColorMap["Gifts"] = R.color.gift_bg
        bgColorMap["Pets"] = R.color.pets_bg
        bgColorMap["Debt Payment"] = R.color.debt_bg
        bgColorMap["Subscription"] = R.color.subscription_bg
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionVH {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(R.layout.transaction_view_item, parent, false)
        return TransactionVH(view)
    }

    @SuppressLint("SetTextI18n")
    override fun onBindViewHolder(holder: TransactionVH, position: Int) {
        val transaction = transactions[position]

        val symbol = PrefsHelper.getSelectedCountrySymbol(context)
        val date = transaction.date
        val price = symbol + transaction.price.toString()
        val formatter = SimpleDateFormat("hh:mm a", Locale.ENGLISH) // or "HH:mm" for 24hr format
        val stringDate = formatter.format(date)

        holder.title.text = transaction.title
        holder.category.text = transaction.category
        holder.time.text = stringDate


        if (transaction.type == "Expense") {
            holder.price.setTextColor(ContextCompat.getColor(context, R.color.red))
            holder.price.text = "- $price"
        } else if (transaction.type == "Income") {
            holder.price.setTextColor(ContextCompat.getColor(context, R.color.green))
            holder.price.text = "+ $price"
        }

        if (iconMap.containsKey(transaction.category)) {
            holder.image.setColorFilter(
                ContextCompat.getColor(
                    context,
                    iconColorMap[transaction.category]!!
                )
            )
            holder.image.backgroundTintList =
                ContextCompat.getColorStateList(context, bgColorMap[transaction.category]!!)
            holder.image.setImageResource(iconMap[transaction.category]!!)
        }

        holder.card.setOnClickListener {
            val intent = Intent(context, TransactionDetailsActivity::class.java)
            val gson = Gson()
            val transactionJson = gson.toJson(transaction)
            intent.putExtra("transaction", transactionJson)
            ContextCompat.startActivity(context, intent, null)
            if (context is Activity) {
                context.finish()
            }

        }

    }

    override fun getItemCount(): Int = transactions.size

    class TransactionVH(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val image: ImageView = itemView.findViewById(R.id.imageView7)
        val category: TextView = itemView.findViewById(R.id.textView21)
        val title: TextView = itemView.findViewById(R.id.textView22)
        val price: TextView = itemView.findViewById(R.id.textView23)
        val time: TextView = itemView.findViewById(R.id.textView24)
        val card = itemView
    }
}