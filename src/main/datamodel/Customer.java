package datamodel;

import java.util.ArrayList;
import java.util.List;


public class Customer {

    private long id = -1;
    private String name = "";
    private String firstNames = "";
    private final List<String> contacts = new ArrayList<>();

    // ========== Konstruktoren ==========

    public Customer() {
    }

    public Customer(String fullName) {
        name(fullName);
    }

    // ========== ID ==========

    public long getId() {
        return id;
    }

    public Customer setId(long id) {
    if (this.id != -1) return this;      // nur einmal setzbar
    if (id <= 0) return this;             // nur positive Werte
    this.id = id;
    return this;
}


    // ========== Name / First names ==========

    public String getName() {
        return name;
    }

    public String getFirstNames() {
        return firstNames;
    }

  public Customer setName(String name) {
    if (name == null) 
        throw new IllegalArgumentException("name argument is null");
    name = clean(name);
    if (name.isEmpty()) 
        return this;  // ← Bei leerem String: nichts tun, this zurückgeben
    this.name = name;
    return this;
}

public Customer setFirstNames(String firstNames) {
    if (firstNames == null) 
        throw new IllegalArgumentException("firstName argument is null");
    firstNames = clean(firstNames);
    // Leere Strings sind erlaubt für firstNames
    this.firstNames = firstNames;
    return this;
}

  public Customer name(String fullName) {

    if (fullName == null)
        throw new IllegalArgumentException("name argument is null");

    fullName = fullName.trim();
    if (fullName.isEmpty())
        throw new IllegalArgumentException("name argument is empty");

    // 🔥 ZUERST: Nachname, Vorname (Komma / Semikolon)
    if (fullName.contains(",") || fullName.contains(";")) {
        String[] parts = fullName.split("[,;]", 2);

        String last = clean(parts[0]);
        String first = parts.length > 1 ? clean(parts[1]) : "";

        setName(last);
        setFirstNames(first);
        return this;
    }

    // 🔥 DANACH erst clean()
    fullName = clean(fullName);

    // Normalfall: Vorname(n) Nachname
    String[] parts = fullName.split("\\s+");

    if (parts.length == 1) {
        setName(parts[0]);
        setFirstNames("");
        return this;
    }

    setName(parts[parts.length - 1]);

    String firstNames = String.join(" ",
            java.util.Arrays.copyOf(parts, parts.length - 1));

    setFirstNames(firstNames);

    return this;
}


    // ========== Contacts ==========

    public Customer setContacts(String contacts) {
        this.contacts.clear();
        if (contacts == null) throw new IllegalArgumentException();
        if (!contacts.isBlank()) this.contacts.add(contacts);
        return this;
    }

    public Customer addContact(String contact) {
    if (contact == null)
        throw new IllegalArgumentException("contact argument is null");

    contact = contact.trim();

    if (contact.isEmpty())
        return this; // ❗ leere Kontakte NICHT speichern

    contacts.add(contact);
    return this;
}


    public Customer removeContact(int i) {
        if (i >= 0 && i < contacts.size()) contacts.remove(i);
        return this;
    }

    public String getContacts() {
        return String.join(", ", contacts);
    }

    public Iterable<String> getContactsAsIterable() {
        return contacts;
    }

    public String contact(int i) {
        if (i < 0 || i >= contacts.size()) return "";
        return contacts.get(i);
    }

    // ========== Helpers ==========

  private String clean(String s) {
    if (s == null) return null;
    
    s = s.trim();
    
    // Äußere Anführungszeichen entfernen
    if ((s.startsWith("\"") && s.endsWith("\"")) || 
        (s.startsWith("'") && s.endsWith("'"))) {
        s = s.substring(1, s.length() - 1).trim();
    }
    
    // Mehrfach-Leerzeichen reduzieren
    s = s.replaceAll("\\s+", " ").trim();
    
    return s;
}
}
