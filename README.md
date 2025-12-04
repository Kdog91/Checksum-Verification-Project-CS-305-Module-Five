Project Overview

This project demonstrates how cryptographic hash functions (checksums) can be used to verify data integrity and prevent tampering during file distribution. You implemented a secure checksum generator using Java’s MessageDigest API and exposed the results through a RESTful endpoint.

The goal is to ensure that a business can safely distribute its public key, and clients can verify that the downloaded key has not been changed, corrupted, or replaced by a malicious third party.

🎯 Key Learning Objectives

This project demonstrates your ability to:

🔒 Recommend a collision-resistant hashing algorithm

🧠 Justify why that algorithm is secure

💻 Implement Java code that generates a cryptographic checksum

🌐 Expose the checksum through a REST API

✔ Verify output in a secure browser

🧩 Recommended Algorithm Cipher

SHA-256 was selected as the appropriate encryption/hash algorithm.

✔ Why SHA-256?

It is part of the SHA-2 family, which is widely trusted and used in modern security systems.

It is collision-resistant, meaning two different inputs cannot realistically produce the same hash.

It is recommended by industry leaders such as NIST.

Older algorithms like MD5 and SHA-1 are vulnerable to collisions and should not be used.

📝 Justification (High-Level Overview)

A collision occurs when two different inputs create the same checksum. If collisions are possible, a hacker could disguise a malicious file so that it appears valid.

SHA-256 avoids this problem because:

It produces a 256-bit hash, making brute-force collisions computationally impossible.

It is widely used in SSL certificates, blockchain systems, code signing, and secure web communication.

It has not been compromised like MD5 or SHA-1.

Avoiding collisions is essential for integrity verification—especially when distributing public keys, which attackers often try to replace.

⚙️ Checksum Generation Process

The Java program was refactored to:

Add your first and last name to the unique text string

Initialize a MessageDigest object with SHA-256

Convert the digest to a hashed byte array

Convert the byte array into a hexadecimal checksum

Return all information through a REST API endpoint

✔ Java Steps Used
MessageDigest md = MessageDigest.getInstance("SHA-256");
byte[] hashBytes = md.digest(uniqueString.getBytes());
String checksum = bytesToHex(hashBytes);

✔ REST Route Example
@RequestMapping("/checksum")
public String getChecksum() {
    return "{ name: 'Janai Wright', algorithm: 'SHA-256', checksum: '" + checksum + "' }";
}

🌐 Verification

After running the application:

Open a browser

Navigate to your REST endpoint (example):

http://localhost:8080/checksum


Verify that the output displays:

Your full name

The algorithm used

The generated checksum

A screenshot of your browser output was included in your template submission.
