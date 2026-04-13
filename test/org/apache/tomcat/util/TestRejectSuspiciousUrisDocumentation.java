/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.apache.tomcat.util;

import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.Assert;
import org.junit.Test;

public class TestRejectSuspiciousUrisDocumentation {

    private static final String WARNING_SNIPPET =
            "reverse proxies may normalize the request target before forwarding it to Tomcat";

    @Test
    public void testConnectorDocsWarnAboutReverseProxyNormalization() throws Exception {
        assertContainsWarning(Path.of("webapps/docs/config/http.xml"));
        assertContainsWarning(Path.of("webapps/docs/config/ajp.xml"));
        assertContainsWarning(Path.of("webapps/docs/security-howto.xml"));
    }


    private static void assertContainsWarning(Path path) throws Exception {
        String content = Files.readString(path).replaceAll("\\s+", " ");
        Assert.assertTrue(path + " should warn that reverse proxy normalization can bypass rejectSuspiciousURIs",
                content.contains(WARNING_SNIPPET));
    }
}
