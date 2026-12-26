# AGENTS.md

## Jackson 3 enum creators

This project runs on Jackson 3 (`tools.jackson`). When mapping an enum from an int value with `@JsonCreator`, always set `mode = JsonCreator.Mode.DELEGATING`. Jackson 3 reads an unqualified creator as properties-based when a getter matches the factory parameter name, such as `getType()` beside `fromType(int type)`. In that case Jackson passes a String to the int parameter and deserialization fails with a ClassCastException. Working example: `DiscordChannel.ChannelType`. Upstream issue: FasterXML/jackson-databind#6164.