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

import org.junit.jupiter.api.Test;

public class GitHubManagerTest {

    @Test
    public void testGetIssuesDelegatesToRestClient() {
        GitHubClient mockClient = (authHeader, sort) -> {
            assertEquals("update", sort);
            return "[{\"id\":1,\"title\":\"Test Issue\"}]";
        };

        GitHubManager manager = new GitHubManager(mockClient);
        String issues = manager.getIssues();
        assertEquals("[{\"id\":1,\"title\":\"Test Issue\"}]", issues);
    }

}
