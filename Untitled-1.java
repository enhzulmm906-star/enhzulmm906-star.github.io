import {_ as T} from "./nuxt-link.f2f70511.js";
import {S as N} from "./social-share.ccb5dfa1.js";
import {a as S, S as M, l as E, m as j, al as B, am as H, r as l, b as n, c as _, e, t as g, j as a, F as p, k as h, q as u, w as d, o} from "./entry.bd32745c.js";
import {N as I, P as z} from "./pagination.4d395bd4.js";
import {G as D} from "./grid.1ae6f293.js";
import {L as G} from "./_loading.a765f404.js";
import {N as P} from "./noDataEmpty.65682ecf.js";
const C = {
    name: "[id]",
    components: {
        NoDataEmpty: P,
        Loader: G,
        SocialShare: N,
        Swiper: M,
        SwiperSlide: E
    },
    data() {
        return {
            newsdetail_data: {},
            news_tustei_data: null,
            other_images: null,
            loading: !1,
            loading_news_tustei_data: !0,
            modules: [D, I, z],
            breakpoints: {
                320: {
                    slidesPerView: 1,
                    spaceBetween: 24
                },
                375: {
                    slidesPerView: 1,
                    spaceBetween: 24
                },
                768: {
                    slidesPerView: 2,
                    spaceBetween: 24
                },
                1024: {
                    slidesPerView: 3,
                    spaceBetween: 24
                },
                1280: {
                    slidesPerView: 3,
                    spaceBetween: 24
                }
            }
        }
    },
    computed: {
        ...j(["languages", "language"]),
        getCurrentLanguage() {
            return this.$store.state.language
        }
    },
    mounted() {
        this.getNewsDetailInfo()
    },
    methods: {
        dateFormat(t) {
            let c = "";
            return t != null && (c = t.substr(0, 10)),
            c
        },
        getNewsDetailInfo() {
            this.loading = !0,
            this.$apollo.query({
                query: B,
                fetchPolicy: "no-cache",
                variables: {
                    news_id: this.$route.params.id.toString()
                }
            }).then( ({data: t}) => {
                t.view_medee_medeelel !== null && (t.view_medee_medeelel.length > 0 && (this.newsdetail_data = t.view_medee_medeelel[0],
                t.view_medee_medeelel[0].holbootoi_zuraguud !== null && t.view_medee_medeelel[0].holbootoi_zuraguud !== "" && t.view_medee_medeelel[0].holbootoi_zuraguud !== "[]" && (this.other_images = JSON.parse(t.view_medee_medeelel[0].holbootoi_zuraguud)),
                this.getNewsDetailTustei()),
                this.loading = !1)
            }
            )
        },
        getNewsDetailTustei() {
            this.$apollo.query({
                query: H,
                fetchPolicy: "no-cache",
                variables: {
                    medee_type: this.newsdetail_data.medee_type,
                    self_id: this.newsdetail_data.id
                }
            }).then( ({data: t}) => {
                t.view_medee_medeelel !== null && (t.view_medee_medeelel.length > 0 && (this.news_tustei_data = t.view_medee_medeelel),
                this.loading_news_tustei_data = !1)
            }
            )
        }
    }
}
  , V = {
    class: "container mx-auto max-w-7xl py-10 px-12"
}
  , F = {
    key: 1,
    class: "space-y-10"
}
  , A = {
    class: "text-regal-primary-color space-y-6"
}
  , q = ["innerHTML"]
  , R = {
    class: "space-y-2"
}
  , U = {
    class: "h-52 md:h-80 lg:h-96 xl:h-115 border rounded-xl"
}
  , O = ["src"]
  , W = {
    class: "flex items-center justify-between text-primary_color font-semibold"
}
  , J = ["innerHTML"]
  , K = ["innerHTML"]
  , Q = {
    class: "flex items-center justify-end space-x-2"
}
  , X = ["href"]
  , Y = {
    key: 1,
    class: "flex items-center justify-center"
}
  , Z = {
    key: 0,
    class: "grid grid-cols-2 md:grid-cols-3 lg:grid-cols-4 text-center justify-center w-full gap-4"
}
  , $ = {
    key: 0,
    class: "space-y-6"
}
  , ee = e("div", {
    class: "text-2xl text-blue_color leading-6 font-bold"
}, "Төстэй мэдээ", -1)
  , te = {
    class: "space-y-6 swiper_style_two"
}
  , se = {
    class: "rounded-xl space-y-1"
}
  , oe = {
    class: "group relative cursor-pointer items-center justify-center overflow-hidden transition-shadow rounded-xl"
}
  , ie = {
    class: "",
    style: {
        height: "226px!important"
    }
}
  , ne = ["src"]
  , le = e("div", {
    class: "absolute inset-0 top-0 right-0"
}, [e("div", {
    class: "opacity-0 hover:opacity-100 transition-all duration-300 flex items-center justify-center h-full bg-primary_color bg-opacity-50",
    style: {
        background: "rgba(15, 49, 120, 0.5)"
    }
}, [e("span", {
    class: "text-sm text-white font-medium"
}, "Дэлгэрэнгүй")])], -1)
  , ae = {
    class: "space-y-2 text-regal-primary-color"
}
  , re = {
    class: "flex items-center justify-between text-[13px] text-primary_color font-semibold"
}
  , de = ["innerHTML"]
  , ce = {
    class: ""
}
  , _e = ["innerHTML"];
function ue(t, c, me, ge, s, r) {
    const w = l("loader")
      , f = l("social-share")
      , m = l("font-awesome-icon")
      , y = l("a-image")
      , v = l("a-image-preview-group")
      , x = T
      , b = l("swiper-slide")
      , L = l("swiper");
    return o(),
    n("div", V, [s.loading ? (o(),
    _(w, {
        key: 0
    })) : (o(),
    n("div", F, [e("div", A, [e("div", {
        class: "text-2xl text-regal-primary-color leading-6 font-bold",
        innerHTML: s.newsdetail_data.garchig
    }, null, 8, q), e("div", R, [e("div", U, [e("img", {
        alt: "image",
        class: "w-full h-full object-cover rounded-xl",
        src: s.newsdetail_data.zurag != null ? t.$IMAGE_URL + s.newsdetail_data.zurag : "/images/no-image-width.svg"
    }, null, 8, O)]), e("div", W, [e("span", {
        innerHTML: s.newsdetail_data.news_type
    }, null, 8, J), e("span", null, g(r.dateFormat(s.newsdetail_data.ognoo)), 1)])]), e("div", {
        class: "text-justify leading-6 text-regal-primary-color",
        innerHTML: s.newsdetail_data.delgerengui
    }, null, 8, K), e("div", Q, [a(f), s.newsdetail_data.attachment !== null ? (o(),
    n("a", {
        key: 0,
        href: t.$IMAGE_URL + (r.getCurrentLanguage === "mn",
        s.newsdetail_data.attachment),
        target: "_blank",
        class: "flex items-center justify-center"
    }, [a(m, {
        style: {
            color: "#FBC02D"
        },
        class: "w-5 h-5 p-2 rounded-full border hover:border-gray_color transition duration-300 hover:scale-110 cursor-pointer",
        icon: "fa-solid fa-file-pdf"
    })], 8, X)) : (o(),
    n("a", Y, [a(m, {
        class: "w-5 h-5 p-2 rounded-full text-slate-400 border hover:border-gray_color transition duration-300 hover:scale-110 cursor-pointer",
        icon: "fa-solid fa-file-pdf"
    })]))]), s.other_images !== null ? (o(),
    n("div", Z, [(o(!0),
    n(p, null, h(s.other_images, (i, k) => (o(),
    n("div", {
        class: "imgHorizontalStyle w-full",
        key: k
    }, [a(v, null, {
        default: d( () => [a(y, {
            width: 286,
            src: t.$IMAGE_URL + i.response
        }, null, 8, ["src"])]),
        _: 2
    }, 1024)]))), 128))])) : u("", !0)]), s.loading_news_tustei_data ? u("", !0) : (o(),
    n("div", $, [ee, e("div", te, [s.news_tustei_data !== null ? (o(),
    _(L, {
        key: 0,
        "slides-per-view": 5,
        spaceBetween: 10,
        navigation: !0,
        pagination: {
            clickable: !0
        },
        modules: s.modules,
        class: "RentSwiper",
        breakpoints: s.breakpoints
    }, {
        default: d( () => [(o(!0),
        n(p, null, h(s.news_tustei_data, i => (o(),
        _(b, null, {
            default: d( () => [a(x, {
                to: "/news-detail/" + i.id
            }, {
                default: d( () => [e("div", se, [e("div", oe, [e("div", ie, [e("img", {
                    alt: "",
                    class: "h-full w-full bg-no-repeat object-cover transition-transform duration-700 group-hover:scale-110",
                    src: i.zurag != null ? t.$IMAGE_URL + i.zurag : "/images/no-image-width.svg"
                }, null, 8, ne)]), le]), e("div", ae, [e("div", re, [e("span", {
                    class: "",
                    innerHTML: (r.getCurrentLanguage === "mn",
                    i.news_type)
                }, null, 8, de), e("span", ce, g(r.dateFormat(i.ognoo)), 1)]), e("div", {
                    class: "leading-4 line-clamp-2 uppercase",
                    innerHTML: (r.getCurrentLanguage === "mn",
                    i.garchig)
                }, null, 8, _e)])])]),
                _: 2
            }, 1032, ["to"])]),
            _: 2
        }, 1024))), 256))]),
        _: 1
    }, 8, ["modules", "breakpoints"])) : u("", !0)])]))]))])
}
const be = S(C, [["render", ue]]);
export {be as default};
