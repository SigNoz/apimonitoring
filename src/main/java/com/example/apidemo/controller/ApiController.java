package com.example.apidemo.controller;

import com.example.apidemo.service.ApiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ApiController {
    
    private final ApiService apiService;
    
    public ApiController(ApiService apiService) {
        this.apiService = apiService;
    }
    
    // GitHub API endpoints
    @GetMapping("/github/users/{username}")
    public ResponseEntity<String> getGithubUser(@PathVariable String username) {
        return apiService.getGithubUser(username);
    }
    
    @GetMapping("/github/users/{username}/repos")
    public ResponseEntity<String> getGithubUserRepos(@PathVariable String username) {
        return apiService.getGithubUserRepos(username);
    }
    
    @GetMapping("/github/users/{username}/followers")
    public ResponseEntity<String> getGithubUserFollowers(@PathVariable String username) {
        return apiService.getGithubUserFollowers(username);
    }
    
    @GetMapping("/github/users/{username}/following")
    public ResponseEntity<String> getGithubUserFollowing(@PathVariable String username) {
        return apiService.getGithubUserFollowing(username);
    }
    
    @GetMapping("/github/users/{username}/starred")
    public ResponseEntity<String> getGithubUserStarred(@PathVariable String username) {
        return apiService.getGithubUserStarred(username);
    }
    
    @GetMapping("/github/users/{username}/events")
    public ResponseEntity<String> getGithubUserEvents(@PathVariable String username) {
        return apiService.getGithubUserEvents(username);
    }
    
    @GetMapping("/github/repos/{owner}/{repo}")
    public ResponseEntity<String> getGithubRepo(@PathVariable String owner, @PathVariable String repo) {
        return apiService.getGithubRepo(owner, repo);
    }
    
    @GetMapping("/github/repos/{owner}/{repo}/commits")
    public ResponseEntity<String> getGithubRepoCommits(@PathVariable String owner, @PathVariable String repo) {
        return apiService.getGithubRepoCommits(owner, repo);
    }
    
    @GetMapping("/github/repos/{owner}/{repo}/issues")
    public ResponseEntity<String> getGithubRepoIssues(@PathVariable String owner, @PathVariable String repo) {
        return apiService.getGithubRepoIssues(owner, repo);
    }
    
    @GetMapping("/github/repos/{owner}/{repo}/pulls")
    public ResponseEntity<String> getGithubRepoPulls(@PathVariable String owner, @PathVariable String repo) {
        return apiService.getGithubRepoPulls(owner, repo);
    }
    
    @GetMapping("/github/repos/{owner}/{repo}/contributors")
    public ResponseEntity<String> getGithubRepoContributors(@PathVariable String owner, @PathVariable String repo) {
        return apiService.getGithubRepoContributors(owner, repo);
    }
    
    @GetMapping("/github/repos/{owner}/{repo}/languages")
    public ResponseEntity<String> getGithubRepoLanguages(@PathVariable String owner, @PathVariable String repo) {
        return apiService.getGithubRepoLanguages(owner, repo);
    }
    
    @GetMapping("/github/repos/{owner}/{repo}/readme")
    public ResponseEntity<String> getGithubRepoReadme(@PathVariable String owner, @PathVariable String repo) {
        return apiService.getGithubRepoReadme(owner, repo);
    }
    
    @GetMapping("/github/search/repositories")
    public ResponseEntity<String> searchGithubRepositories(
            @RequestParam String q,
            @RequestParam(required = false) String sort,
            @RequestParam(required = false) String order) {
        return apiService.searchGithubRepositories(q, sort, order);
    }
    
    @GetMapping("/github/search/code")
    public ResponseEntity<String> searchGithubCode(@RequestParam String q) {
        return apiService.searchGithubCode(q);
    }
    
    @GetMapping("/github/search/issues")
    public ResponseEntity<String> searchGithubIssues(@RequestParam String q) {
        return apiService.searchGithubIssues(q);
    }
    
    @GetMapping("/github/orgs/{org}")
    public ResponseEntity<String> getGithubOrg(@PathVariable String org) {
        return apiService.getGithubOrg(org);
    }
    
    @GetMapping("/github/orgs/{org}/repos")
    public ResponseEntity<String> getGithubOrgRepos(@PathVariable String org) {
        return apiService.getGithubOrgRepos(org);
    }
    
    @GetMapping("/github/orgs/{org}/members")
    public ResponseEntity<String> getGithubOrgMembers(@PathVariable String org) {
        return apiService.getGithubOrgMembers(org);
    }
    
    // Reddit endpoints
    @GetMapping("/reddit/top/{subreddit}")
    public ResponseEntity<String> getRedditTopPosts(@PathVariable String subreddit) {
        return apiService.getRedditTopPosts(subreddit);
    }
    
    @GetMapping("/reddit/new/{subreddit}")
    public ResponseEntity<String> getRedditNewPosts(@PathVariable String subreddit) {
        return apiService.getRedditNewPosts(subreddit);
    }
    
    @GetMapping("/reddit/rising/{subreddit}")
    public ResponseEntity<String> getRedditRisingPosts(@PathVariable String subreddit) {
        return apiService.getRedditRisingPosts(subreddit);
    }
    
    // HackerNews endpoints
    @GetMapping("/hackernews/top")
    public ResponseEntity<String> getHackerNewsTopStories() {
        return apiService.getHackerNewsTopStories();
    }
    
    @GetMapping("/hackernews/new")
    public ResponseEntity<String> getHackerNewsNewStories() {
        return apiService.getHackerNewsNewStories();
    }
    
    @GetMapping("/hackernews/best")
    public ResponseEntity<String> getHackerNewsBestStories() {
        return apiService.getHackerNewsBestStories();
    }
    
    @GetMapping("/hackernews/item/{itemId}")
    public ResponseEntity<String> getHackerNewsItem(@PathVariable String itemId) {
        return apiService.getHackerNewsItem(itemId);
    }
    
    @GetMapping("/hackernews/user/{userId}")
    public ResponseEntity<String> getHackerNewsUser(@PathVariable String userId) {
        return apiService.getHackerNewsUser(userId);
    }
    
    // Giphy endpoints
    @GetMapping("/giphy/search")
    public ResponseEntity<String> searchGiphy(
            @RequestParam String q,
            @RequestParam(defaultValue = "10") String limit) {
        return apiService.searchGiphy(q, limit);
    }
    
    @GetMapping("/giphy/trending")
    public ResponseEntity<String> getTrendingGifs(
            @RequestParam(defaultValue = "10") String limit) {
        return apiService.getTrendingGifs(limit);
    }

    @GetMapping("/giphy/random")
    public ResponseEntity<String> getRandomGif(
            @RequestParam(required = false) String tag) {
        return apiService.getRandomGif(tag);
    }
    
    // Joke endpoints
    @GetMapping("/jokes/random")
    public ResponseEntity<String> getRandomJoke(
            @RequestParam(defaultValue = "Any") String category) {
        return apiService.getRandomJoke(category);
    }
    
    @GetMapping("/jokes/categories")
    public ResponseEntity<String> getJokeCategories() {
        return apiService.getJokeCategories();
    }
    
    // NASA API endpoints
    @GetMapping("/nasa/apod")
    public ResponseEntity<String> getNasaApod(
            @RequestParam(required = false) String date) {
        if (date != null) {
            return apiService.getNasaApodByDate(date);
        }
        return apiService.getNasaApod();
    }

    @GetMapping("/nasa/mars/photos")
    public ResponseEntity<String> getMarsPhotos(
            @RequestParam String sol) {
        return apiService.getMarsPhotos(sol);
    }

    @GetMapping("/nasa/neo")
    public ResponseEntity<String> getNearEarthObjects(
            @RequestParam String startDate,
            @RequestParam String endDate) {
        return apiService.getNearEarthObjects(startDate, endDate);
    }

    // Test endpoint for OpenTelemetry
    @GetMapping("/test/trace")
    public ResponseEntity<String> testTrace() {
        return ResponseEntity.ok("Tracing is working!");
    }
} 