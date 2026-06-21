/*
 * MIT License
 *
 * Copyright (c) 2022, Apptastic Software
 *
 * Permission is hereby granted, free of charge, to any person obtaining a copy
 * of this software and associated documentation files (the "Software"), to deal
 * in the Software without restriction, including without limitation the rights
 * to use, copy, modify, merge, publish, distribute, sublicense, and/or sell
 * copies of the Software, and to permit persons to whom the Software is
 * furnished to do so, subject to the following conditions:
 *
 * The above copyright notice and this permission notice shall be included in all
 * copies or substantial portions of the Software.
 *
 * THE SOFTWARE IS PROVIDED "AS IS", WITHOUT WARRANTY OF ANY KIND, EXPRESS OR
 * IMPLIED, INCLUDING BUT NOT LIMITED TO THE WARRANTIES OF MERCHANTABILITY,
 * FITNESS FOR A PARTICULAR PURPOSE AND NONINFRINGEMENT. IN NO EVENT SHALL THE
 * AUTHORS OR COPYRIGHT HOLDERS BE LIABLE FOR ANY CLAIM, DAMAGES OR OTHER
 * LIABILITY, WHETHER IN AN ACTION OF CONTRACT, TORT OR OTHERWISE, ARISING FROM,
 * OUT OF OR IN CONNECTION WITH THE SOFTWARE OR THE USE OR OTHER DEALINGS IN THE
 * SOFTWARE.
 */
package com.apptasticsoftware.rssreader;

import com.apptasticsoftware.rssreader.internal.ChannelImpl;
import com.apptasticsoftware.rssreader.internal.ItemImpl;

import java.io.IOException;
import java.net.http.HttpClient;
import java.nio.file.Path;
import java.util.stream.Stream;

/**
 * Class for reading RSS (Rich Site Summary) and Atom types of web feeds.
 */
public class RssReader extends AbstractRssReader<Channel, Item> {

    /**
     * Constructor
     */
    public RssReader() {
        super();
    }

    /**
     * Constructor
     * @param httpClient http client
     */
    public RssReader(HttpClient httpClient) {
        super(httpClient);
    }

    @Override
    protected Channel createChannel(DateTimeParser dateTimeParser) {
        return new ChannelImpl(dateTimeParser);
    }

    @Override
    protected Item createItem(DateTimeParser dateTimeParser) {
        return new ItemImpl(dateTimeParser);
    }

    /**
     * Read RSS feed from a local file.
     * @param filePath path to the RSS feed file.
     * @return Stream of items
     * @throws IOException Fail to read file or its content
     */
    @Override
    public Stream<Item> readFromFile(Path filePath) throws IOException {
        return super.readFromFile(filePath);
    }

    /**
     * Read RSS feed from XML string content.
     * @param xml XML string containing the RSS feed.
     * @return Stream of items
     */
    @Override
    public Stream<Item> readFromString(String xml) {
        return super.readFromString(xml);
    }

}