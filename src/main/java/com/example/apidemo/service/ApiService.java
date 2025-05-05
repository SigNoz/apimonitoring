package com.example.apidemo.service;

import com.example.apidemo.config.ApiConfig;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

@Service
public class ApiService {
    private final ApiConfig apiConfig;
    private final RestTemplate restTemplate;
    private final Random random = new Random();

    @Autowired
    public ApiService(ApiConfig apiConfig, RestTemplate restTemplate) {
        this.apiConfig = apiConfig;
        this.restTemplate = restTemplate;
    }

    // Giphy API endpoints
    public ResponseEntity<String> getGiphySearch(String query) {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("q", query);
        queryParams.put("limit", "10");
        return executeRequest(apiConfig.getGiphySearchUrl(), "GIPHY", null, queryParams);
    }

    public ResponseEntity<String> getGiphyTrending() {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("limit", "10");
        return executeRequest(apiConfig.getGiphyTrendingUrl(), "GIPHY", null, queryParams);
    }

    // Joke API endpoints
    public ResponseEntity<String> getRandomJoke(String category) {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("category", category);
        return executeRequest(apiConfig.getJokesRandomUrl(), "JOKE", null, queryParams);
    }

    public ResponseEntity<String> getJokeCategories() {
        return executeRequest(apiConfig.getJokesCategoriesUrl(), "JOKE", null, null);
    }

    // GitHub API endpoints
    public ResponseEntity<String> getGithubUser(String username) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("username", username);
        return executeRequest(apiConfig.getGithubUsersUrl(), "GITHUB", pathParams, null);
    }

    public ResponseEntity<String> getGithubUserRepos(String username) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("username", username);
        return executeRequest(apiConfig.getGithubUsersUrl() + "/{username}/repos", "GITHUB", pathParams, null);
    }

    public ResponseEntity<String> getGithubUserFollowers(String username) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("username", username);
        return executeRequest(apiConfig.getGithubUsersUrl() + "/{username}/followers", "GITHUB", pathParams, null);
    }

    public ResponseEntity<String> getGithubUserFollowing(String username) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("username", username);
        return executeRequest(apiConfig.getGithubUsersUrl() + "/{username}/following", "GITHUB", pathParams, null);
    }

    public ResponseEntity<String> getGithubUserStarred(String username) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("username", username);
        return executeRequest(apiConfig.getGithubUsersUrl() + "/{username}/starred", "GITHUB", pathParams, null);
    }

    public ResponseEntity<String> getGithubUserEvents(String username) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("username", username);
        return executeRequest(apiConfig.getGithubUsersUrl() + "/{username}/events", "GITHUB", pathParams, null);
    }

    public ResponseEntity<String> getGithubRepo(String owner, String repo) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("owner", owner);
        pathParams.put("repo", repo);
        return executeRequest(apiConfig.getGithubReposUrl(), "GITHUB", pathParams, null);
    }

    public ResponseEntity<String> getGithubRepoCommits(String owner, String repo) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("owner", owner);
        pathParams.put("repo", repo);
        return executeRequest(apiConfig.getGithubCommitsUrl(), "GITHUB", pathParams, null);
    }

    public ResponseEntity<String> getGithubRepoIssues(String owner, String repo) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("owner", owner);
        pathParams.put("repo", repo);
        return executeRequest(apiConfig.getGithubReposUrl() + "/{owner}/{repo}/issues", "GITHUB", pathParams, null);
    }

    public ResponseEntity<String> getGithubRepoPulls(String owner, String repo) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("owner", owner);
        pathParams.put("repo", repo);
        return executeRequest(apiConfig.getGithubReposUrl() + "/{owner}/{repo}/pulls", "GITHUB", pathParams, null);
    }

    public ResponseEntity<String> getGithubRepoContributors(String owner, String repo) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("owner", owner);
        pathParams.put("repo", repo);
        return executeRequest(apiConfig.getGithubContributorsUrl(), "GITHUB", pathParams, null);
    }

    public ResponseEntity<String> getGithubRepoLanguages(String owner, String repo) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("owner", owner);
        pathParams.put("repo", repo);
        return executeRequest(apiConfig.getGithubLanguagesUrl(), "GITHUB", pathParams, null);
    }

    public ResponseEntity<String> getGithubRepoReadme(String owner, String repo) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("owner", owner);
        pathParams.put("repo", repo);
        return executeRequest(apiConfig.getGithubReposUrl() + "/{owner}/{repo}/readme", "GITHUB", pathParams, null);
    }

    public ResponseEntity<String> searchGithubRepos(String query, String sort, String order) {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("q", query);
        if (sort != null) queryParams.put("sort", sort);
        if (order != null) queryParams.put("order", order);
        return executeRequest("https://api.github.com/search/repositories", "GITHUB", null, queryParams);
    }

    public ResponseEntity<String> searchGithubRepositories(String query, String sort, String order) {
        return searchGithubRepos(query, sort, order);
    }

    public ResponseEntity<String> searchGithubCode(String query) {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("q", query);
        return executeRequest("https://api.github.com/search/code", "GITHUB", null, queryParams);
    }

    public ResponseEntity<String> searchGithubIssues(String query) {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("q", query);
        return executeRequest("https://api.github.com/search/issues", "GITHUB", null, queryParams);
    }

    public ResponseEntity<String> getGithubOrg(String org) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("org", org);
        return executeRequest("https://api.github.com/orgs/{org}", "GITHUB", pathParams, null);
    }

    public ResponseEntity<String> getGithubOrgRepos(String org) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("org", org);
        return executeRequest("https://api.github.com/orgs/{org}/repos", "GITHUB", pathParams, null);
    }

    public ResponseEntity<String> getGithubOrgMembers(String org) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("org", org);
        return executeRequest("https://api.github.com/orgs/{org}/members", "GITHUB", pathParams, null);
    }

    // Reddit API endpoints
    public ResponseEntity<String> getRedditHot() {
        return executeRequest(apiConfig.getRedditHotUrl(), "REDDIT", null, null);
    }

    public ResponseEntity<String> getRedditNew() {
        return executeRequest(apiConfig.getRedditNewUrl(), "REDDIT", null, null);
    }

    public ResponseEntity<String> getRedditTop() {
        return executeRequest(apiConfig.getRedditTopUrl(), "REDDIT", null, null);
    }

    public ResponseEntity<String> getRedditRising() {
        return executeRequest(apiConfig.getRedditRisingUrl(), "REDDIT", null, null);
    }

    public ResponseEntity<String> getRedditTopPosts(String subreddit) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("subreddit", subreddit);
        return executeRequest(apiConfig.getRedditTopUrl(), "REDDIT", pathParams, null);
    }

    public ResponseEntity<String> getRedditNewPosts(String subreddit) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("subreddit", subreddit);
        return executeRequest(apiConfig.getRedditNewUrl(), "REDDIT", pathParams, null);
    }

    public ResponseEntity<String> getRedditRisingPosts(String subreddit) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("subreddit", subreddit);
        return executeRequest(apiConfig.getRedditRisingUrl(), "REDDIT", pathParams, null);
    }

    // HackerNews API endpoints
    public ResponseEntity<String> getHackerNewsTopStories() {
        return executeRequest(apiConfig.getHackerNewsTopUrl(), "HACKERNEWS", null, null);
    }

    public ResponseEntity<String> getHackerNewsNewStories() {
        return executeRequest(apiConfig.getHackerNewsNewUrl(), "HACKERNEWS", null, null);
    }

    public ResponseEntity<String> getHackerNewsBestStories() {
        return executeRequest(apiConfig.getHackerNewsBestUrl(), "HACKERNEWS", null, null);
    }

    public ResponseEntity<String> getHackerNewsItem(String itemId) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("id", itemId);
        return executeRequest(apiConfig.getHackerNewsItemUrl(), "HACKERNEWS", pathParams, null);
    }

    public ResponseEntity<String> getHackerNewsUser(String userId) {
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("id", userId);
        return executeRequest(apiConfig.getHackerNewsUserUrl(), "HACKERNEWS", pathParams, null);
    }

    // NASA API endpoints
    public ResponseEntity<String> getNasaApod() {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("api_key", apiConfig.getNasaKey());
        return executeRequest(apiConfig.getNasaApodUrl(), "NASA", null, queryParams);
    }

    public ResponseEntity<String> getNasaApodByDate(String date) {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("api_key", apiConfig.getNasaKey());
        queryParams.put("date", date);
        return executeRequest(apiConfig.getNasaApodUrl(), "NASA", null, queryParams);
    }

    public ResponseEntity<String> getMarsPhotos(String sol) {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("api_key", apiConfig.getNasaKey());
        queryParams.put("sol", sol);
        return executeRequest(apiConfig.getNasaMarsPhotosUrl(), "NASA", null, queryParams);
    }

    public ResponseEntity<String> getNearEarthObjects(String startDate, String endDate) {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("api_key", apiConfig.getNasaKey());
        queryParams.put("start_date", startDate);
        queryParams.put("end_date", endDate);
        return executeRequest(apiConfig.getNasaNeoUrl(), "NASA", null, queryParams);
    }

    // Giphy API endpoints
    public ResponseEntity<String> searchGiphy(String query, String limit) {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("q", query);
        queryParams.put("limit", limit);
        return executeRequest(apiConfig.getGiphySearchUrl(), "GIPHY", null, queryParams);
    }

    public ResponseEntity<String> getTrendingGifs(String limit) {
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("limit", limit);
        return executeRequest(apiConfig.getGiphyTrendingUrl(), "GIPHY", null, queryParams);
    }

    public ResponseEntity<String> getRandomGif(String tag) {
        Map<String, String> queryParams = new HashMap<>();
        if (tag != null) {
            queryParams.put("tag", tag);
        }
        return executeRequest(apiConfig.getGiphyRandomUrl(), "GIPHY", null, queryParams);
    }

    private ResponseEntity<String> executeRequest(String url, String apiName, Map<String, String> pathParams, Map<String, String> queryParams) {
        try {
            // Build URL with path parameters
            String fullUrl = url;
            if (pathParams != null) {
                for (Map.Entry<String, String> entry : pathParams.entrySet()) {
                    fullUrl = fullUrl.replace("{" + entry.getKey() + "}", entry.getValue());
                }
            }

            // Build URL with query parameters
            UriComponentsBuilder builder = UriComponentsBuilder.fromHttpUrl(fullUrl);
            if (queryParams != null) {
                queryParams.forEach(builder::queryParam);
            }

            // Create request with appropriate headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            
            // Add API key to headers or query params based on API
            switch (apiName) {
                case "GIPHY":
                    if (apiConfig.getGiphyKey() == null || apiConfig.getGiphyKey().equals("DEMO_KEY")) {
                        throw new HttpClientErrorException(HttpStatus.UNAUTHORIZED, 
                            "Giphy API key not configured. Please set GIPHY_API_KEY environment variable.");
                    }
                    builder.queryParam("api_key", apiConfig.getGiphyKey());
                    break;
                case "GITHUB":
                    if (apiConfig.getGithubKey() == null || apiConfig.getGithubKey().equals("DEMO_KEY")) {
                        throw new HttpClientErrorException(HttpStatus.UNAUTHORIZED, 
                            "GitHub API key not configured. Please set GITHUB_API_KEY environment variable.");
                    }
                    headers.setBearerAuth(apiConfig.getGithubKey());
                    break;
                case "REDDIT":
                    if (apiConfig.getRedditKey() == null || apiConfig.getRedditKey().equals("DEMO_KEY")) {
                        throw new HttpClientErrorException(HttpStatus.UNAUTHORIZED, 
                            "Reddit API key not configured. Please set REDDIT_API_KEY environment variable.");
                    }
                    headers.setBearerAuth(apiConfig.getRedditKey());
                    headers.set("User-Agent", "spring-boot-api-demo/1.0.0 (by /u/apidemo)");
                    break;
                case "NASA":
                    if (apiConfig.getNasaKey() == null || apiConfig.getNasaKey().equals("DEMO_KEY")) {
                        throw new HttpClientErrorException(HttpStatus.TOO_MANY_REQUESTS, 
                            "NASA API key not configured or rate limit exceeded. Please set NASA_API_KEY environment variable.");
                    }
                    // NASA API key is added as query parameter
                    break;
                case "HACKERNEWS":
                    // HackerNews doesn't require API key
                    break;
            }

            // Make the request
            HttpEntity<String> entity = new HttpEntity<>(headers);
            ResponseEntity<String> response = restTemplate.exchange(
                builder.toUriString(),
                HttpMethod.GET,
                entity,
                String.class
            );

            // Handle rate limits
            if (response.getStatusCode() == HttpStatus.TOO_MANY_REQUESTS) {
                throw new HttpClientErrorException(HttpStatus.TOO_MANY_REQUESTS, 
                    "Rate limit exceeded. Please try again later.");
            }

            return response;

        } catch (HttpClientErrorException e) {
            if (e.getStatusCode() == HttpStatus.TOO_MANY_REQUESTS) {
                return ResponseEntity.status(HttpStatus.TOO_MANY_REQUESTS)
                    .body("Rate limit exceeded. Please try again later.");
            }
            return ResponseEntity.status(e.getStatusCode())
                .body(e.getResponseBodyAsString());
        } catch (HttpServerErrorException e) {
            return ResponseEntity.status(e.getStatusCode())
                .body(e.getResponseBodyAsString());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body("An error occurred: " + e.getMessage());
        }
    }

    private ResponseEntity<String> simulateRandomError() {
        int errorCode = random.nextInt(3);
        switch (errorCode) {
            case 0:
                throw new HttpClientErrorException(HttpStatus.BAD_REQUEST, "Simulated bad request error");
            case 1:
                throw new HttpClientErrorException(HttpStatus.UNAUTHORIZED, "Simulated unauthorized error");
            default:
                throw new HttpServerErrorException(HttpStatus.INTERNAL_SERVER_ERROR, "Simulated server error");
        }
    }
} 