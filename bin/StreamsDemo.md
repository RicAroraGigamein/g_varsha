### Streams
Can be sequential or parallel
stream() → sequential processing.
parallelStream() → parallel processing (multi-threading).

Pipeline of operations → A stream pipeline consists of:
    Source (collection, array, generator, I/O, etc.)
    Intermediate Operations (filter, map, sorted, distinct, etc.) → return another Stream.
    Terminal Operations (forEach, collect, reduce, count, etc.) → produce a result, end of pipeline.

## Intermediate Operations (lazy)

    filter(Predicate)
    map(Function)
    flatMap(Function)
    distinct()
    sorted()
    limit(n)
    skip(n)



### Terminal Operations

    forEach(Consumer)
    collect(Collector)
    reduce(BinaryOperator)
    count()
    min(Comparator)
    max(Comparator)
    anyMatch, allMatch, noneMatch
    findFirst, findAny








1. E-Commerce Websites (Amazon, Flipkart)

    When a customer searches or browses, the system has millions of products. Streams are used to:
    Filter items (e.g., “show only mobiles under ₹20,000 with 4+ stars”)
    Sort results (e.g., “most popular first”)
    Recommend products (e.g., “top 5 trending laptops”)
    Process reviews in bulk (average ratings, most common keywords, etc.)

🔹 2. Banking & Financial Systems
        Banks handle huge transaction histories. Streams help to:
        Detect suspicious transactions (filter all transactions above a certain limit or unusual location)
        Summarize data (monthly statements, average spending, top 3 spending categories)
        Parallel process data (running fraud checks across millions of transactions at once)

🔹 3. Healthcare Systems
        Hospitals maintain large patient databases. Streams are used to:
        Extract patients with certain conditions (e.g., “all patients with diabetes & age > 50”)
        Analyze reports (e.g., “average blood pressure of patients last month”)
        Generate dashboards (top 10 most prescribed medicines, busiest doctors)

🔹 4. Social Media Platforms (Instagram, YouTube, LinkedIn)
        These platforms deal with billions of user interactions daily. Streams help to:
        Filter feeds (show posts from friends or relevant interests)
        Rank content (sort by most likes, comments, or recent uploads)
        Recommend users to follow or videos to watch
        Summarize analytics (total watch time, top hashtags, trending topics)

🔹 5. Log Analysis & Monitoring Systems

In IT companies, servers generate gigantic log files every second. Streams can:

Filter errors from normal logs

Count number of warnings/errors per hour

Detect patterns (e.g., repeated login failures → possible hacking attempt)

Run analysis in parallel for speed