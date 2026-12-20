    workspace "MMS" "Matchmaking System" {

    model {
        u = person "User"
        admin = person "Admin"
        discordBot = softwareSystem "Discord Bot"
        mms = softwareSystem "Matchmaking System" {
            backend = container "Backend" {
                discordApiAdapter = component "Discord API Adapter"
                player = component "Player"
                ranking = component "Ranking"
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
        matchMaker -> ranking "Get players ranking"
        matchMaker -> player "[Add player to ranking if not present]"

        match -> channelCreator "Create channel"
        match -> ranking "Update players ranking"

        player -> ranking "Create player"
        player -> ranking "Remove player"
        player -> ranking "Get player statistics"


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
