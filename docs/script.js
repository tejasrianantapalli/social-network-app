const API_BASE_URL = 'http://localhost:8080/users';

/* =========================
   REGISTER USER
========================= */
document.getElementById('registerForm').addEventListener('submit', async (e) => {
    e.preventDefault();

    const username = document.getElementById('regUsername').value;
    const email = document.getElementById('regEmail').value;

    try {
        const response = await fetch(
            `${API_BASE_URL}/register?username=${username}&email=${email}`,
            { method: 'POST' }
        );

        const user = await response.json();

        document.getElementById('registerResult').textContent =
            `User "${user.username}" registered successfully`;

        document.getElementById('registerForm').reset();
    } catch (err) {
        document.getElementById('registerResult').textContent =
            'Error registering user';
    }
});

/* =========================
   ADD FRIEND
========================= */
document.getElementById('addFriendForm').addEventListener('submit', async (e) => {
    e.preventDefault();

    const username = document.getElementById('username').value;
    const friendUsername = document.getElementById('friendUsername').value;

    try {
        await fetch(
            `${API_BASE_URL}/${username}/add-friend/${friendUsername}`,
            { method: 'POST' }
        );

        document.getElementById('addFriendResult').textContent =
            `${username} and ${friendUsername} are now friends`;

        document.getElementById('addFriendForm').reset();
    } catch (err) {
        document.getElementById('addFriendResult').textContent =
            'Error adding friend';
    }
});

/* =========================
   VIEW FRIENDS (FIXED)
========================= */
document.getElementById('viewFriendsForm').addEventListener('submit', async (e) => {
    e.preventDefault();

    const username = document.getElementById('viewUsername').value;

    try {
        const response = await fetch(`${API_BASE_URL}/${username}/friends`);

        if (!response.ok) {
            throw new Error('Request failed');
        }

        const friends = await response.json();

        const resultDiv = document.getElementById('friendsResult');

        if (!friends || friends.length === 0) {
            resultDiv.textContent = `${username} has no friends yet`;
        } else {
            resultDiv.innerHTML =
                `<strong>${username}'s Friends:</strong><br>` +
                friends.map(f => `• ${f}`).join('<br>');
        }
    } catch (err) {
        document.getElementById('friendsResult').textContent =
            'Error fetching friends';
    }
});

/* =========================
   VIEW MUTUAL FRIENDS (FIXED)
========================= */
document.getElementById('mutualFriendsForm').addEventListener('submit', async (e) => {
    e.preventDefault();

    const user1 = document.getElementById('user1').value;
    const user2 = document.getElementById('user2').value;

    try {
        const response = await fetch(
            `${API_BASE_URL}/mutual?u1=${user1}&u2=${user2}`
        );

        if (!response.ok) {
            throw new Error('Request failed');
        }

        const mutuals = await response.json();
        const resultDiv = document.getElementById('mutualResult');

        if (!mutuals || mutuals.length === 0) {
            resultDiv.textContent = 'No mutual friends';
        } else {
            resultDiv.innerHTML =
                `<strong>Mutual Friends:</strong><br>` +
                mutuals.map(m => `• ${m}`).join('<br>');
        }
    } catch (err) {
        document.getElementById('mutualResult').textContent =
            'Error fetching mutual friends';
    }
});

/* =========================
   VIEW ALL USERS
========================= */
document.getElementById('viewAllUsers').addEventListener('click', async () => {
    try {
        const response = await fetch(API_BASE_URL);

        if (!response.ok) {
            throw new Error('Request failed');
        }

        const users = await response.json();
        const resultDiv = document.getElementById('allUsersResult');

        if (!users || users.length === 0) {
            resultDiv.textContent = 'No users registered yet';
        } else {
            resultDiv.innerHTML =
                `<strong>All Users:</strong><br>` +
                users.map(u => `${u.username} (${u.email})`).join('<br>');
        }
    } catch (err) {
        document.getElementById('allUsersResult').textContent =
            'Error fetching users';
    }
});
