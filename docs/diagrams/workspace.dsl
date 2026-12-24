    workspace "MMS" "Matchmaking System" {

    model {
        u = person "User"
        admin = person "Admin"
        discordBot = softwareSystem "Discord Bot"
        mms = softwareSystem "Matchmaking System" {
            backend = container "Backend" {
                discordApiAdapter = component "Discord API Adapter"
                player = component "Player"
                player_statistics = component "Player statistics"
                channelCreator = component "Channel Creator"
                matchMaker = component "Matchmaker"
                match = component "Match"
            }
            db = container "Database" {
                tags "Database"
            }
        }

        u -> discordBot "Interacts with"

        admin -> discordBot "Manages"

        discordBot -> discordApiAdapter "Sends requests to"

        discordApiAdapter -> player "Remove player"
        discordApiAdapter -> player "Show player statistics"
        discordApiAdapter -> player "Show top players"
        discordApiAdapter -> channelCreator "Create channel"
        discordApiAdapter -> matchMaker "Join queue"
        discordApiAdapter -> matchMaker "Leave queue"
        discordApiAdapter -> match "Submit match result"
        discordApiAdapter -> match "Confirm match result"
        discordApiAdapter -> match "Manually cancel match"

        matchMaker -> match "Create match"
        matchMaker -> player_statistics "Get players statistics"
        matchMaker -> player "[Add player to ranking if not present]"

        match -> channelCreator "Create channel"
        match -> player_statistics "Update players ranking"

        player -> player_statistics "Create player"
        player -> player_statistics "Remove player"
        player -> player_statistics "Get player statistics"


    }

    views {
        systemLandscape "MMS_Landscape" {
            include *
            autoLayout lr
        }

        component backend backend_components {
            include *
            autoLayout lr
        }

        styles {
            element "Element" {
                color #ffffff
            }
            element "Person" {
                background #05527d
                stroke #05527d
                shape person
            }
            element "Container" {
                background #0773af
            }
            element "Component" {
                background #2390b9
            }
            element "Database" {
                background #0773af
                shape cylinder
            }
            element "Software System" {
                background #0773af
            }
            element "Boundary" {
                strokeWidth 5
            }
            relationship "Relationship" {
                thickness 4
            }
            relationship "Event" {
                dashed false
            }
        }
    }

    configuration {
        scope softwaresystem
    }

}
