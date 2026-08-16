package com.example.studentprofile

import android.net.Uri
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    // UI Components
    private lateinit var ivProfilePicture: ImageView
    private lateinit var tvProfileInitials: TextView
    private lateinit var frameProfilePicture: FrameLayout
    private lateinit var fabEditPhoto: FloatingActionButton

    private lateinit var etFullName: TextInputEditText
    private lateinit var etStudentId: TextInputEditText
    private lateinit var actvProgramme: MaterialAutoCompleteTextView
    private lateinit var actvDepartment: MaterialAutoCompleteTextView
    private lateinit var etSemester: TextInputEditText
    private lateinit var etEmail: TextInputEditText
    private lateinit var etPhone: TextInputEditText

    private lateinit var tilFullName: TextInputLayout
    private lateinit var tilStudentId: TextInputLayout
    private lateinit var tilProgramme: TextInputLayout
    private lateinit var tilDepartment: TextInputLayout
    private lateinit var tilSemester: TextInputLayout
    private lateinit var tilEmail: TextInputLayout
    private lateinit var tilPhone: TextInputLayout

    private lateinit var btnSave: Button
    private lateinit var btnClear: Button
    private lateinit var btnEdit: Button

    private lateinit var tvHeaderTitle: TextView
    private lateinit var cardProfilePicture: com.google.android.material.card.MaterialCardView
    private lateinit var cardMainInfo: com.google.android.material.card.MaterialCardView

    private var isEditMode = true

    // Activity result launcher for picking a profile picture
    private val selectImageLauncher = registerForActivityResult(
        ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        uri?.let {
            ivProfilePicture.setImageURI(it)
            ivProfilePicture.visibility = View.VISIBLE
            tvProfileInitials.visibility = View.GONE
            Toast.makeText(this, "Profile picture updated", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        initViews()
        setupDropdowns()
        setupListeners()
        setupColorPicker()

        // Listener for profile picture selection
        val photoPickerAction = View.OnClickListener { view ->
            animateClick(view)
            if (isEditMode) {
                selectImageLauncher.launch("image/*")
            } else {
                Toast.makeText(this, "Please enable edit mode to change the picture", Toast.LENGTH_SHORT).show()
            }
        }

        frameProfilePicture.setOnClickListener(photoPickerAction)
        fabEditPhoto.setOnClickListener(photoPickerAction)

        // Toggle between edit and view modes
        btnEdit.setOnClickListener { view ->
            animateClick(view)
            isEditMode = !isEditMode
            toggleFormFields(isEditMode)
            val stateText = if (isEditMode) "Edit mode enabled" else "Viewing profile"
            Toast.makeText(this, stateText, Toast.LENGTH_SHORT).show()
        }

        btnClear.setOnClickListener { view ->
            animateClick(view)
            clearFormFields()
        }

        btnSave.setOnClickListener { view ->
            animateClick(view)
            if (validateForm()) {
                isEditMode = false
                toggleFormFields(false)
                Toast.makeText(this, "Profile saved successfully!", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun initViews() {
        ivProfilePicture = findViewById(R.id.ivProfilePicture)
        tvProfileInitials = findViewById(R.id.tvProfileInitials)
        frameProfilePicture = findViewById(R.id.frameProfilePicture)
        fabEditPhoto = findViewById(R.id.fabEditPhoto)

        etFullName = findViewById(R.id.etFullName)
        etStudentId = findViewById(R.id.etStudentId)
        actvProgramme = findViewById(R.id.actvProgramme)
        actvDepartment = findViewById(R.id.actvDepartment)
        etSemester = findViewById(R.id.etSemester)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)

        tilFullName = findViewById(R.id.tilFullName)
        tilStudentId = findViewById(R.id.tilStudentId)
        tilProgramme = findViewById(R.id.tilProgramme)
        tilDepartment = findViewById(R.id.tilDepartment)
        tilSemester = findViewById(R.id.tilSemester)
        tilEmail = findViewById(R.id.tilEmail)
        tilPhone = findViewById(R.id.tilPhone)

        btnSave = findViewById(R.id.btnSave)
        btnClear = findViewById(R.id.btnClear)
        btnEdit = findViewById(R.id.btnEdit)

        tvHeaderTitle = findViewById(R.id.tvHeaderTitle)
        cardProfilePicture = findViewById(R.id.cardProfilePicture)
        cardMainInfo = findViewById(R.id.cardMainInfo)
    }

    private fun setupListeners() {
        // Automatically generate initials based on the full name input
        etFullName.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                updateInitials(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    private fun updateInitials(name: String) {
        if (ivProfilePicture.visibility == View.VISIBLE) return

        val initials = name.trim().split(" ")
            .filter { it.isNotEmpty() }
            .map { it[0].uppercase() }
            .take(2)
            .joinToString("")

        tvProfileInitials.text = if (initials.isEmpty()) "SP" else initials
    }

    private fun setupColorPicker() {
        findViewById<View>(R.id.colorSwatchNavy).setOnClickListener { updateThemeColor(R.color.color_navy) }
        findViewById<View>(R.id.colorSwatchSaffron).setOnClickListener { updateThemeColor(R.color.color_saffron) }
        findViewById<View>(R.id.colorSwatchEmerald).setOnClickListener { updateThemeColor(R.color.color_emerald) }
        findViewById<View>(R.id.colorSwatchRoyal).setOnClickListener { updateThemeColor(R.color.color_royal) }
        findViewById<View>(R.id.colorSwatchMaroon).setOnClickListener { updateThemeColor(R.color.color_maroon) }
        findViewById<View>(R.id.colorSwatchTeal).setOnClickListener { updateThemeColor(R.color.color_teal) }
    }

    private fun updateThemeColor(colorRes: Int) {
        if (!isEditMode) return
        
        val color = ContextCompat.getColor(this, colorRes)
        
        tvHeaderTitle.setTextColor(color)
        btnSave.backgroundTintList = android.content.res.ColorStateList.valueOf(color)
        
        // Update FAB theme and icon contrast
        fabEditPhoto.backgroundTintList = android.content.res.ColorStateList.valueOf(color)
        fabEditPhoto.imageTintList = android.content.res.ColorStateList.valueOf(
            ContextCompat.getColor(this, android.R.color.white)
        )

        cardProfilePicture.strokeColor = color
        cardMainInfo.strokeColor = color
        
        Toast.makeText(this, "Theme updated", Toast.LENGTH_SHORT).show()
    }

    private fun setupDropdowns() {
        val departments = resources.getStringArray(R.array.departments)
        val deptAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, departments)
        actvDepartment.setAdapter(deptAdapter)

        actvDepartment.setOnItemClickListener { _, _, position, _ ->
            val programArrayId = when (position) {
                0 -> R.array.programs_civil
                1 -> R.array.programs_architecture
                2 -> R.array.programs_computing
                3 -> R.array.programs_electrical
                4 -> R.array.programs_mechanical
                else -> -1
            }

            if (programArrayId != -1) {
                val programs = resources.getStringArray(programArrayId)
                val progAdapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, programs)
                actvProgramme.setText("", false)
                actvProgramme.setAdapter(progAdapter)
                tilProgramme.isEnabled = true
            }
        }
        
        tilProgramme.isEnabled = false
    }

    private fun validateForm(): Boolean {
        var isValid = true
        
        if (etFullName.text.isNullOrBlank()) {
            tilFullName.error = "Name is required"
            isValid = false
        } else tilFullName.error = null

        if (etStudentId.text.isNullOrBlank()) {
            tilStudentId.error = "ID is required"
            isValid = false
        } else tilStudentId.error = null

        if (actvDepartment.text.isNullOrBlank()) {
            tilDepartment.error = "Required"
            isValid = false
        } else tilDepartment.error = null

        val phone = etPhone.text.toString()
        if (phone.length != 8) {
            tilPhone.error = "Invalid mobile number (8 digits)"
            isValid = false
        } else if (!phone.startsWith("17") && !phone.startsWith("77")) {
            tilPhone.error = "Must start with 17 or 77"
            isValid = false
        } else tilPhone.error = null

        return isValid
    }

    private fun toggleFormFields(enabled: Boolean) {
        val layouts = arrayOf(tilFullName, tilStudentId, tilProgramme, tilDepartment, tilSemester, tilEmail, tilPhone)
        for (layout in layouts) {
            layout.isEnabled = enabled
            layout.animate().alpha(if (enabled) 1.0f else 0.7f).setDuration(250).start()
        }
        
        btnClear.isEnabled = enabled
        findViewById<View>(R.id.layoutColorPicker).visibility = if (enabled) View.VISIBLE else View.GONE
        
        if (enabled) {
            fabEditPhoto.show()
            btnSave.visibility = View.VISIBLE
            btnSave.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200).start()
        } else {
            fabEditPhoto.hide()
            btnSave.animate().alpha(0f).scaleX(0.8f).scaleY(0.8f).setDuration(200).withEndAction {
                btnSave.visibility = View.GONE
            }.start()
        }
    }

    private fun clearFormFields() {
        etFullName.text?.clear()
        etStudentId.text?.clear()
        actvDepartment.setText("", false)
        actvProgramme.setText("", false)
        etSemester.text?.clear()
        etEmail.text?.clear()
        etPhone.text?.clear()
        
        ivProfilePicture.visibility = View.GONE
        tvProfileInitials.visibility = View.VISIBLE
        tvProfileInitials.text = "SP"
        
        tilFullName.error = null
        tilStudentId.error = null
        tilDepartment.error = null
        tilProgramme.error = null
        tilPhone.error = null
        
        tilProgramme.isEnabled = false
    }

    private fun animateClick(view: View) {
        view.animate()
            .scaleX(0.92f)
            .scaleY(0.92f)
            .setDuration(80)
            .withEndAction {
                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(80).start()
            }.start()
    }
}
