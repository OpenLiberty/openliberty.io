/*******************************************************************************
 * Copyright (c) 2026 IBM Corporation and others.
 * All rights reserved. This program and the accompanying materials
 * are made available under the terms of the Eclipse Public License v1.0
 * which accompanies this distribution, and is available at
 * http://www.eclipse.org/legal/epl-v10.html
 *
 * Contributors:
 *     IBM Corporation - initial API and implementation
 *******************************************************************************/
package io.openliberty.website;

import static org.junit.jupiter.api.Assertions.assertEquals;

import javax.ws.rs.core.Response;

import org.json.JSONObject;
import org.junit.jupiter.api.Test;

public class OpenLibertyEndpointTest {

    @Test
    public void testGetVersionFromJson() throws Exception {
        MavenSearchClient mockMavenSearch = (query, core, rows, wt, sort) -> {
            assertEquals("gav", core);
            assertEquals(20, rows);
            assertEquals("json", wt);
            assertEquals("v desc", sort);

            if (query.contains("liberty-maven-plugin")) {
                return "{\"response\":{\"docs\":[{\"v\":\"3.10.1\"}]}}";
            } else if (query.contains("liberty-gradle-plugin")) {
                return "{\"response\":{\"docs\":[{\"v\":\"3.8.1\"}]}}";
            }
            return "{\"response\":{\"docs\":[]}}";
        };

        OpenLibertyEndpoint endpoint = new OpenLibertyEndpoint(null, null, mockMavenSearch);
        Response response = endpoint.getVersionFromJson();
        assertEquals(200, response.getStatus());

        JSONObject json = new JSONObject((String) response.getEntity());
        assertEquals("3.10.1", json.getString("mavenVersion"));
        assertEquals("3.8.1", json.getString("gradleVersion"));
    }

    @Test
    public void testGithubIssues() {
        GitHubClient mockGitHubClient = (authHeader, sort) -> "[{\"id\":100}]";
        GitHubManager gitHubManager = new GitHubManager(mockGitHubClient);

        OpenLibertyEndpoint endpoint = new OpenLibertyEndpoint(null, gitHubManager, null);
        String issues = endpoint.githubIssues();
        assertEquals("[{\"id\":100}]", issues);
    }

}
