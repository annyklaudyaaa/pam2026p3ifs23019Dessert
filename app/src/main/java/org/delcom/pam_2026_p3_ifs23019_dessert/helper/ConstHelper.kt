package org.delcom.pam_2026_p3_ifs23019_dessert.helper

class ConstHelper {

    // Route Names
    enum class RouteNames(val path: String) {
        Home(path = "home"),
        Profile(path = "profile"),
        Desserts(path = "desserts"),
        DessertDetail(path = "desserts/{name}"),
    }
}
