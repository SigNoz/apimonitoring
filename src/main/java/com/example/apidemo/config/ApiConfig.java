package com.example.apidemo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import org.springframework.boot.context.properties.ConfigurationProperties;
import lombok.Data;

@Configuration
@ConfigurationProperties(prefix = "api")
@Data
public class ApiConfig {
    
    // API Keys
    @Value("${api.giphy.key}")
    private String giphyKey;
    
    @Value("${api.github.key}")
    private String githubKey;
    
    @Value("${api.reddit.key}")
    private String redditKey;
    
    @Value("${api.hackernews.key:}")
    private String hackernewsKey;
    
    @Value("${api.nasa.key}")
    private String nasaKey;
    
    // Giphy API endpoints
    @Value("${api.giphy.search-url}")
    private String giphySearchUrl;
    
    @Value("${api.giphy.trending-url}")
    private String giphyTrendingUrl;
    
    @Value("${api.giphy.random-url}")
    private String giphyRandomUrl;
    
    @Value("${api.giphy.translate-url}")
    private String giphyTranslateUrl;

    // GitHub API endpoints
    @Value("${api.github.repos-url}")
    private String githubReposUrl;
    
    @Value("${api.github.commits-url}")
    private String githubCommitsUrl;
    
    @Value("${api.github.contributors-url}")
    private String githubContributorsUrl;
    
    @Value("${api.github.stargazers-url}")
    private String githubStargazersUrl;
    
    @Value("${api.github.forks-url}")
    private String githubForksUrl;
    
    @Value("${api.github.languages-url}")
    private String githubLanguagesUrl;
    
    @Value("${api.github.tags-url}")
    private String githubTagsUrl;
    
    @Value("${api.github.releases-url}")
    private String githubReleasesUrl;
    
    @Value("${api.github.users-url}")
    private String githubUsersUrl;
    
    @Value("${api.github.search-url}")
    private String githubSearchUrl;
    
    @Value("${api.github.orgs-url}")
    private String githubOrgsUrl;
    
    @Value("${api.github.issues-url}")
    private String githubIssuesUrl;
    
    @Value("${api.github.pulls-url}")
    private String githubPullsUrl;
    
    @Value("${api.github.readme-url}")
    private String githubReadmeUrl;
    
    // Reddit API endpoints
    @Value("${api.reddit.hot-url}")
    private String redditHotUrl;
    
    @Value("${api.reddit.new-url}")
    private String redditNewUrl;
    
    @Value("${api.reddit.top-url}")
    private String redditTopUrl;
    
    @Value("${api.reddit.rising-url}")
    private String redditRisingUrl;
    
    @Value("${api.reddit.comments-url}")
    private String redditCommentsUrl;

    // HackerNews API endpoints
    @Value("${api.hackernews.top-url}")
    private String hackerNewsTopUrl;
    
    @Value("${api.hackernews.new-url}")
    private String hackerNewsNewUrl;
    
    @Value("${api.hackernews.best-url}")
    private String hackerNewsBestUrl;
    
    @Value("${api.hackernews.item-url}")
    private String hackerNewsItemUrl;
    
    @Value("${api.hackernews.user-url}")
    private String hackerNewsUserUrl;

    // Joke API endpoints
    @Value("${api.jokes.random-url}")
    private String jokesRandomUrl;
    
    @Value("${api.jokes.categories-url}")
    private String jokesCategoriesUrl;

    // Public API endpoints
    @Value("${api.public.quotes-url}")
    private String publicQuotesUrl;
    
    @Value("${api.public.dogs-url}")
    private String publicDogsUrl;
    
    @Value("${api.public.cats-url}")
    private String publicCatsUrl;
    
    @Value("${api.public.ducks-url}")
    private String publicDucksUrl;
    
    @Value("${api.public.foxes-url}")
    private String publicFoxesUrl;
    
    @Value("${api.public.pokemon-url}")
    private String publicPokemonUrl;
    
    @Value("${api.public.rickandmorty-url}")
    private String publicRickAndMortyUrl;
    
    @Value("${api.public.spacex-url}")
    private String publicSpacexUrl;

    // NASA API endpoints
    @Value("${api.nasa.apod-url}")
    private String nasaApodUrl;
    
    @Value("${api.nasa.mars-photos-url}")
    private String nasaMarsPhotosUrl;
    
    @Value("${api.nasa.neo-url}")
    private String nasaNeoUrl;

    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
    
    // Getters for API Keys
    public String getGiphyKey() { return giphyKey; }
    public String getGithubKey() { return githubKey; }
    public String getRedditKey() { return redditKey; }
    public String getHackernewsKey() { return hackernewsKey; }
    public String getNasaKey() { return nasaKey; }
    
    // Getters for Giphy
    public String getGiphySearchUrl() { return giphySearchUrl; }
    public String getGiphyTrendingUrl() { return giphyTrendingUrl; }
    public String getGiphyRandomUrl() { return giphyRandomUrl; }
    public String getGiphyTranslateUrl() { return giphyTranslateUrl; }
    
    // Getters for GitHub
    public String getGithubReposUrl() { return githubReposUrl; }
    public String getGithubCommitsUrl() { return githubCommitsUrl; }
    public String getGithubContributorsUrl() { return githubContributorsUrl; }
    public String getGithubStargazersUrl() { return githubStargazersUrl; }
    public String getGithubForksUrl() { return githubForksUrl; }
    public String getGithubLanguagesUrl() { return githubLanguagesUrl; }
    public String getGithubTagsUrl() { return githubTagsUrl; }
    public String getGithubReleasesUrl() { return githubReleasesUrl; }
    public String getGithubUsersUrl() { return githubUsersUrl; }
    public String getGithubSearchUrl() { return githubSearchUrl; }
    public String getGithubOrgsUrl() { return githubOrgsUrl; }
    public String getGithubIssuesUrl() { return githubIssuesUrl; }
    public String getGithubPullsUrl() { return githubPullsUrl; }
    public String getGithubReadmeUrl() { return githubReadmeUrl; }
    
    // Getters for Reddit
    public String getRedditHotUrl() { return redditHotUrl; }
    public String getRedditNewUrl() { return redditNewUrl; }
    public String getRedditTopUrl() { return redditTopUrl; }
    public String getRedditRisingUrl() { return redditRisingUrl; }
    public String getRedditCommentsUrl() { return redditCommentsUrl; }
    
    // Getters for HackerNews
    public String getHackerNewsTopUrl() { return hackerNewsTopUrl; }
    public String getHackerNewsNewUrl() { return hackerNewsNewUrl; }
    public String getHackerNewsBestUrl() { return hackerNewsBestUrl; }
    public String getHackerNewsItemUrl() { return hackerNewsItemUrl; }
    public String getHackerNewsUserUrl() { return hackerNewsUserUrl; }

    // Getters for Joke API
    public String getJokesRandomUrl() { return jokesRandomUrl; }
    public String getJokesCategoriesUrl() { return jokesCategoriesUrl; }

    // Getters for Public APIs
    public String getPublicQuotesUrl() { return publicQuotesUrl; }
    public String getPublicDogsUrl() { return publicDogsUrl; }
    public String getPublicCatsUrl() { return publicCatsUrl; }
    public String getPublicDucksUrl() { return publicDucksUrl; }
    public String getPublicFoxesUrl() { return publicFoxesUrl; }
    public String getPublicPokemonUrl() { return publicPokemonUrl; }
    public String getPublicRickAndMortyUrl() { return publicRickAndMortyUrl; }
    public String getPublicSpacexUrl() { return publicSpacexUrl; }

    // Getters for NASA API
    public String getNasaApodUrl() { return nasaApodUrl; }
    public String getNasaMarsPhotosUrl() { return nasaMarsPhotosUrl; }
    public String getNasaNeoUrl() { return nasaNeoUrl; }
} 