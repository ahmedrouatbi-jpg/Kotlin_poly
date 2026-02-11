package com.example.kotlinpoly

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.kotlinpoly.adapter.ContactAdapter
import com.example.kotlinpoly.databinding.ActivityMainBinding
import com.example.kotlinpoly.model.Contact

// Main screen of the application
class MainActivity : AppCompatActivity() {

    // ViewBinding instance to access views safely without findViewById
    private lateinit var binding: ActivityMainBinding

    // List that holds all contacts to display
    private lateinit var contacts: MutableList<Contact>

    // Adapter that connects contacts data to the RecyclerView
    private lateinit var adapter: ContactAdapter

    // Called when the activity is created
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflates the layout and initializes ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)

        // Sets the activity UI using the root view from ViewBinding
        setContentView(binding.root)

        // Loads a sample list of contacts
        contacts = Contact.getSampleContacts()

        // Initializes and configures the RecyclerView
        setupRecyclerView()
    }

    // Configures RecyclerView behavior and adapter
    private fun setupRecyclerView() {

        // Creates the adapter and defines what happens when a contact is clicked
        adapter = ContactAdapter(contacts) { contact ->
            navigateToDetails(contact)
        }

        // Applies RecyclerView configuration
        binding.contactsRecyclerView.apply {

            // Sets a vertical scrolling layout
            layoutManager = LinearLayoutManager(this@MainActivity)

            // Attaches the adapter to the RecyclerView
            adapter = this@MainActivity.adapter
        }
    }

    // Navigates to the contact details screen
    private fun navigateToDetails(contact: Contact) {

        // Creates an Intent to open ContactDetailActivity
        val intent = Intent(this, ContactDetailActivity::class.java).apply {

            // Passes contact data to the next activity
            putExtra("CONTACT_ID", contact.id)
            putExtra("CONTACT_NAME", contact.name)
            putExtra("CONTACT_PHONE", contact.phone)
            putExtra("CONTACT_EMAIL", contact.email)
        }

        // Starts the details activity
        startActivity(intent)
    }
}
