// SQLite Database Helper for Cordova
// This file demonstrates how to use the cordova-sqlite-storage plugin

class SQLiteHelper {
    constructor() {
        this.db = null;
        this.dbName = 'ramf_database.db';
    }

    // Initialize the database
    initDatabase() {
        return new Promise((resolve, reject) => {
            this.db = window.sqlitePlugin.openDatabase({
                name: this.dbName,
                location: 'default'
            }, (db) => {
                console.log('Database opened successfully');
                this.createTables().then(() => {
                    resolve(db);
                }).catch(reject);
            }, (error) => {
                console.error('Error opening database:', error);
                reject(error);
            });
        });
    }

    // Create necessary tables
    createTables() {
        return new Promise((resolve, reject) => {
            const createTableSQL = `
                CREATE TABLE IF NOT EXISTS channels (
                    id INTEGER PRIMARY KEY AUTOINCREMENT,
                    name TEXT NOT NULL,
                    frequency REAL,
                    symbol_rate INTEGER,
                    polarization TEXT,
                    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
                );
            `;

            this.db.transaction((tx) => {
                tx.executeSql(createTableSQL, [], (tx, result) => {
                    console.log('Tables created successfully');
                    resolve(result);
                }, (tx, error) => {
                    console.error('Error creating tables:', error);
                    reject(error);
                });
            });
        });
    }

    // Insert a new channel
    insertChannel(channelData) {
        return new Promise((resolve, reject) => {
            const sql = 'INSERT INTO channels (name, frequency, symbol_rate, polarization) VALUES (?, ?, ?, ?)';
            const params = [
                channelData.name,
                channelData.frequency,
                channelData.symbol_rate,
                channelData.polarization
            ];

            this.db.transaction((tx) => {
                tx.executeSql(sql, params, (tx, result) => {
                    console.log('Channel inserted successfully');
                    resolve(result.insertId);
                }, (tx, error) => {
                    console.error('Error inserting channel:', error);
                    reject(error);
                });
            });
        });
    }

    // Get all channels
    getAllChannels() {
        return new Promise((resolve, reject) => {
            const sql = 'SELECT * FROM channels ORDER BY created_at DESC';

            this.db.transaction((tx) => {
                tx.executeSql(sql, [], (tx, result) => {
                    const channels = [];
                    for (let i = 0; i < result.rows.length; i++) {
                        channels.push(result.rows.item(i));
                    }
                    resolve(channels);
                }, (tx, error) => {
                    console.error('Error fetching channels:', error);
                    reject(error);
                });
            });
        });
    }

    // Update a channel
    updateChannel(id, channelData) {
        return new Promise((resolve, reject) => {
            const sql = 'UPDATE channels SET name = ?, frequency = ?, symbol_rate = ?, polarization = ? WHERE id = ?';
            const params = [
                channelData.name,
                channelData.frequency,
                channelData.symbol_rate,
                channelData.polarization,
                id
            ];

            this.db.transaction((tx) => {
                tx.executeSql(sql, params, (tx, result) => {
                    console.log('Channel updated successfully');
                    resolve(result.rowsAffected);
                }, (tx, error) => {
                    console.error('Error updating channel:', error);
                    reject(error);
                });
            });
        });
    }

    // Delete a channel
    deleteChannel(id) {
        return new Promise((resolve, reject) => {
            const sql = 'DELETE FROM channels WHERE id = ?';

            this.db.transaction((tx) => {
                tx.executeSql(sql, [id], (tx, result) => {
                    console.log('Channel deleted successfully');
                    resolve(result.rowsAffected);
                }, (tx, error) => {
                    console.error('Error deleting channel:', error);
                    reject(error);
                });
            });
        });
    }

    // Search channels by name
    searchChannels(searchTerm) {
        return new Promise((resolve, reject) => {
            const sql = 'SELECT * FROM channels WHERE name LIKE ? ORDER BY name';
            const params = [`%${searchTerm}%`];

            this.db.transaction((tx) => {
                tx.executeSql(sql, params, (tx, result) => {
                    const channels = [];
                    for (let i = 0; i < result.rows.length; i++) {
                        channels.push(result.rows.item(i));
                    }
                    resolve(channels);
                }, (tx, error) => {
                    console.error('Error searching channels:', error);
                    reject(error);
                });
            });
        });
    }

    // Close the database
    closeDatabase() {
        if (this.db) {
            this.db.close(() => {
                console.log('Database closed successfully');
            }, (error) => {
                console.error('Error closing database:', error);
            });
        }
    }
}

// Global instance
window.sqliteHelper = new SQLiteHelper();

// Example usage when device is ready
document.addEventListener('deviceready', function() {
    console.log('Device is ready, initializing SQLite database...');
    
    // Initialize the database
    window.sqliteHelper.initDatabase().then(() => {
        console.log('SQLite database initialized successfully');
        
        // Example: Insert a sample channel
        const sampleChannel = {
            name: 'Sample Channel',
            frequency: 12500.0,
            symbol_rate: 27500,
            polarization: 'H'
        };
        
        return window.sqliteHelper.insertChannel(sampleChannel);
    }).then((insertId) => {
        console.log('Sample channel inserted with ID:', insertId);
        
        // Example: Get all channels
        return window.sqliteHelper.getAllChannels();
    }).then((channels) => {
        console.log('All channels:', channels);
    }).catch((error) => {
        console.error('Database error:', error);
    });
}, false);
