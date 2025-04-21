package com.mintflow.personal.fragment

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.mintflow.personal.R
import com.mintflow.personal.activity.LogInActivity
import com.mintflow.personal.activity.SettingsActivity
import com.mintflow.personal.data.PrefsHelper
import com.mintflow.personal.model.User

class ProfileFragment : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_profile, container, false)
        val context = requireContext()
        val settingsBtn = view.findViewById<ConstraintLayout>(R.id.settings)
        val exportBtn = view.findViewById<ConstraintLayout>(R.id.export)
        val restoreBtn = view.findViewById<ConstraintLayout>(R.id.restore)
        val logoutBtn = view.findViewById<ConstraintLayout>(R.id.logout)
        val name = view.findViewById<TextView>(R.id.textView45)
        val email = view.findViewById<TextView>(R.id.textView46)

        val userJson = PrefsHelper.getUser(context)
        val user = Gson().fromJson(userJson, User::class.java)

        name.text = user.fullName
        email.text = user.email

        settingsBtn.setOnClickListener {
            val intent = Intent(context, SettingsActivity::class.java)
            startActivity(intent)
        }
        exportBtn.setOnClickListener {

        }
        restoreBtn.setOnClickListener {
        }

        logoutBtn.setOnClickListener {
            PrefsHelper.removeUser(context)
            val intent = Intent(context, LogInActivity::class.java)
            startActivity(intent)
            activity?.finish()
        }



        return view
    }
}