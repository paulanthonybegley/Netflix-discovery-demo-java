-- Sample Categories
INSERT OR IGNORE INTO categories (name) VALUES ('Action');
INSERT OR IGNORE INTO categories (name) VALUES ('Comedy');
INSERT OR IGNORE INTO categories (name) VALUES ('Drama');
INSERT OR IGNORE INTO categories (name) VALUES ('Sci-Fi');
INSERT OR IGNORE INTO categories (name) VALUES ('Thriller');
INSERT OR IGNORE INTO categories (name) VALUES ('Romance');
INSERT OR IGNORE INTO categories (name) VALUES ('Horror');
INSERT OR IGNORE INTO categories (name) VALUES ('Documentary');
INSERT OR IGNORE INTO categories (name) VALUES ('Animation');
INSERT OR IGNORE INTO categories (name) VALUES ('Fantasy');

-- Sample Titles
INSERT OR IGNORE INTO titles (type, title, synopsis, release_year, rating) VALUES ('show', 'Stranger Things', 'When a young boy vanishes, a small town uncovers a mystery involving secret experiments, terrifying supernatural forces, and one strange little girl.', 2016, 8.7);
INSERT OR IGNORE INTO titles (type, title, synopsis, release_year, rating) VALUES ('show', 'The Crown', 'Follows the political rivalries and romance of Queen Elizabeth II''s reign and the events that shaped the second half of the twentieth century.', 2020, 8.5);
INSERT OR IGNORE INTO titles (type, title, synopsis, release_year, rating) VALUES ('show', 'Breaking Bad', 'A high school chemistry teacher diagnosed with inoperable lung cancer turns to manufacturing and selling methamphetamine in order to secure his family''s future.', 2008, 9.5);
INSERT OR IGNORE INTO titles (type, title, synopsis, release_year, rating) VALUES ('show', 'Wednesday', 'Wednesday Addams is expelled from Nevermore Academy and attempts to solve the mystery of the murders that her parents were involved in.', 2022, 8.1);
INSERT OR IGNORE INTO titles (type, title, synopsis, release_year, rating) VALUES ('show', 'Squid Game', 'Hundreds of cash-strapped players accept a strange invitation to compete in children''s games. Inside, a tempting prize awaits with deadly high stakes.', 2021, 8.0);
INSERT OR IGNORE INTO titles (type, title, synopsis, release_year, rating) VALUES ('show', 'The Witcher', 'Geralt of Rivia, a mutated monster-hunter, journeys toward his destiny in a turbulent world where people often prove more wicked than beasts.', 2019, 8.2);
INSERT OR IGNORE INTO titles (type, title, synopsis, release_year, rating) VALUES ('show', 'Money Heist', 'A group of unique robbers attempt to pull off the biggest heist in Spanish history.', 2017, 8.2);
INSERT OR IGNORE INTO titles (type, title, synopsis, release_year, rating) VALUES ('show', 'House of the Dragon', 'The story of the Targaryen civil war that took place about 200 years before events portrayed in Game of Thrones.', 2022, 8.4);
INSERT OR IGNORE INTO titles (type, title, synopsis, release_year, rating) VALUES ('show', 'The Last of Us', 'Joel and Ellie, a pair connected through the hard-scrabble world outside of the safe zones, are forced to endure brutal violence.', 2023, 8.8);
INSERT OR IGNORE INTO titles (type, title, synopsis, release_year, rating) VALUES ('show', 'All of Us Are Dead', 'A high school becomes the center of a terrifying outbreak when a group of students is trapped and must fight for their lives.', 2022, 7.5);
INSERT OR IGNORE INTO titles (type, title, synopsis, release_year, rating) VALUES ('show', '1899', 'Immigrants from different countries are capsized on a migrant ship somewhere in the Atlantic and must discover the terrifying truth.', 2022, 7.5);
INSERT OR IGNORE INTO titles (type, title, synopsis, release_year, rating) VALUES ('show', 'Dark', 'A missing child leads four families to discover an intricate web of secrets spanning across time.', 2017, 8.7);

-- Link titles to categories
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (1, 7);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (1, 4);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (2, 3);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (3, 3);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (3, 5);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (4, 1);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (4, 7);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (5, 1);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (5, 5);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (6, 1);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (6, 10);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (6, 4);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (7, 5);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (8, 1);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (8, 10);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (9, 5);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (9, 3);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (10, 7);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (10, 5);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (11, 5);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (11, 3);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (12, 5);
INSERT OR IGNORE INTO title_categories (title_id, category_id) VALUES (12, 3);

-- Sample Artwork
INSERT OR IGNORE INTO artwork (title_id, url, width, height, type) VALUES (1, 'https://image.tmdb.org/t/p/w500/49WJfeN0moxe9ofFXPzAd3Hm2oV.jpg', 500, 750, 'poster');
INSERT OR IGNORE INTO artwork (title_id, url, width, height, type) VALUES (1, 'https://image.tmdb.org/t/p/w780/56v9jJ3sCozRhm4XhX8l9U1x2VQ.jpg', 780, 439, 'backdrop');
INSERT OR IGNORE INTO artwork (title_id, url, width, height, type) VALUES (2, 'https://image.tmdb.org/t/p/w500/1eb0rV7NozqMyy6u9L1XjnMasS.jpg', 500, 750, 'poster');
INSERT OR IGNORE INTO artwork (title_id, url, width, height, type) VALUES (3, 'https://image.tmdb.org/t/p/w500/ggFHVNu6YYI5L9pCfOacjizRGt.jpg', 500, 750, 'poster');
INSERT OR IGNORE INTO artwork (title_id, url, width, height, type) VALUES (4, 'https://image.tmdb.org/t/p/w500/9PFt4D5RplhxknTUJ7UmuUBvy5y.jpg', 500, 750, 'poster');
INSERT OR IGNORE INTO artwork (title_id, url, width, height, type) VALUES (5, 'https://image.tmdb.org/t/p/w500/fiex9w4U3zO2rY3P8YhXJn9n7VF.jpg', 500, 750, 'poster');
INSERT OR IGNORE INTO artwork (title_id, url, width, height, type) VALUES (6, 'https://image.tmdb.org/t/p/w500/7vjaCdMw15FEbXRLLQcPOdKZz3k.jpg', 500, 750, 'poster');
INSERT OR IGNORE INTO artwork (title_id, url, width, height, type) VALUES (7, 'https://image.tmdb.org/t/p/w500/mxhnN9oC8N1oT3y7v2JAPXW0F.jpg', 500, 750, 'poster');
INSERT OR IGNORE INTO artwork (title_id, url, width, height, type) VALUES (8, 'https://image.tmdb.org/t/p/w500/2x2lxAO4r3r2r2r2r2r2r2r2.jpg', 500, 750, 'poster');
INSERT OR IGNORE INTO artwork (title_id, url, width, height, type) VALUES (9, 'https://image.tmdb.org/t/p/w500/uKvEgXYyX6Li93GCozF5n8J84MY.jpg', 500, 750, 'poster');
INSERT OR IGNORE INTO artwork (title_id, url, width, height, type) VALUES (10, 'https://image.tmdb.org/t/p/w500/uKvEgXYyX6Li93GCozF5n8J84MY.jpg', 500, 750, 'poster');
INSERT OR IGNORE INTO artwork (title_id, url, width, height, type) VALUES (11, 'https://image.tmdb.org/t/p/w500/6iL2PTGqW8r2r2r2r2r2r2r2.jpg', 500, 750, 'poster');
INSERT OR IGNORE INTO artwork (title_id, url, width, height, type) VALUES (12, 'https://image.tmdb.org/t/p/w500/3lxFOy31Wri8Y8r2r2r2r2r2.jpg', 500, 750, 'poster');

-- Sample watch history
INSERT OR IGNORE INTO watch_history (user_id, title_id, progress_seconds, completed) VALUES (1, 1, 2700, 0);
INSERT OR IGNORE INTO watch_history (user_id, title_id, progress_seconds, completed) VALUES (1, 3, 5400, 1);
INSERT OR IGNORE INTO watch_history (user_id, title_id, progress_seconds, completed) VALUES (1, 5, 1800, 0);
INSERT OR IGNORE INTO watch_history (user_id, title_id, progress_seconds, completed) VALUES (2, 2, 3600, 1);
INSERT OR IGNORE INTO watch_history (user_id, title_id, progress_seconds, completed) VALUES (2, 4, 1200, 0);

-- Sample user lists
INSERT OR IGNORE INTO user_lists (user_id, title_id, list_type) VALUES (1, 1, 'my_list');
INSERT OR IGNORE INTO user_lists (user_id, title_id, list_type) VALUES (1, 3, 'my_list');
INSERT OR IGNORE INTO user_lists (user_id, title_id, list_type) VALUES (1, 5, 'my_list');
INSERT OR IGNORE INTO user_lists (user_id, title_id, list_type) VALUES (2, 2, 'my_list');
INSERT OR IGNORE INTO user_lists (user_id, title_id, list_type) VALUES (2, 4, 'my_list');