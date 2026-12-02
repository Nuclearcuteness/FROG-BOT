package p320k5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;
import p041E6.C0900B;
import p050F6.AbstractC1130L;
import p050F6.AbstractC1148q;
import p093K6.InterfaceC2717d;
import p102L6.EnumC2975a;
import p111M6.AbstractC3103i;
import p129P.AbstractC3487a;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5444k;
import p241b7.C6433e;
import p241b7.C6434f;
import p266e7.AbstractC7049p;
import p266e7.AbstractC7056w;
import p293h7.InterfaceC7631D;
import p449z7.C12504y;
import p449z7.C12505z;

/* renamed from: k5.W6 */
/* loaded from: classes3.dex */
public final class C9198W6 extends AbstractC3103i implements InterfaceC5044e {

    /* renamed from: q */
    public C12505z f38765q;

    /* renamed from: r */
    public C9235a7 f38766r;

    /* renamed from: s */
    public int f38767s;

    /* renamed from: t */
    public int f38768t;

    /* renamed from: u */
    public int f38769u;

    /* renamed from: v */
    public final /* synthetic */ String f38770v;

    /* renamed from: w */
    public final /* synthetic */ String f38771w;

    /* renamed from: x */
    public final /* synthetic */ String f38772x;

    /* renamed from: y */
    public final /* synthetic */ int f38773y;

    /* renamed from: z */
    public final /* synthetic */ EnumC9062H4 f38774z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9198W6(String str, String str2, String str3, int i8, EnumC9062H4 enumC9062H4, InterfaceC2717d interfaceC2717d) {
        super(2, interfaceC2717d);
        this.f38770v = str;
        this.f38771w = str2;
        this.f38772x = str3;
        this.f38773y = i8;
        this.f38774z = enumC9062H4;
    }

    @Override // p186V6.InterfaceC5044e
    /* renamed from: i */
    public final Object mo3i(Object obj, Object obj2) {
        return ((C9198W6) mo4m((InterfaceC2717d) obj2, (InterfaceC7631D) obj)).mo5p(C0900B.f3255a);
    }

    @Override // p111M6.AbstractC3095a
    /* renamed from: m */
    public final InterfaceC2717d mo4m(InterfaceC2717d interfaceC2717d, Object obj) {
        return new C9198W6(this.f38770v, this.f38771w, this.f38772x, this.f38773y, this.f38774z, interfaceC2717d);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0580 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0386 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0129 A[LOOP:4: B:212:0x0123->B:214:0x0129, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02fe A[SYNTHETIC] */
    @Override // p111M6.AbstractC3095a
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mo5p(Object obj) {
        Object obj2;
        String str;
        EnumC9062H4 enumC9062H4;
        C12505z m19777d;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        int i8;
        Object m15386a;
        C9235a7 c9235a7;
        String str8;
        String str9;
        String str10;
        List m2345h0;
        Iterator it;
        C9235a7 c9235a72;
        Object m15386a2;
        int i9;
        C12505z c12505z;
        int i10;
        JSONArray optJSONArray;
        C6433e it2;
        int i11;
        boolean equals;
        String str11;
        String str12;
        int i12;
        C6433e c6433e;
        String str13;
        JSONArray jSONArray;
        boolean z8;
        String str14;
        boolean z9;
        String optString;
        String str15;
        String optString2;
        Pattern compile;
        String str16;
        String optString3;
        C9141Q2 c9141q2;
        String str17;
        JSONObject optJSONObject;
        JSONArray optJSONArray2;
        JSONObject optJSONObject2;
        JSONArray jSONArray2;
        C6433e it3;
        String str18;
        String str19;
        C9141Q2 c9141q22;
        EnumC2975a enumC2975a = EnumC2975a.f10724m;
        int i13 = this.f38769u;
        String str20 = "type";
        EnumC9062H4 enumC9062H42 = this.f38774z;
        int i14 = this.f38773y;
        if (i13 == 0) {
            AbstractC4759u.m7881Y(obj);
            Iterator it4 = C9235a7.f38924a.m15390c().iterator();
            while (true) {
                if (!it4.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it4.next();
                Iterator it5 = it4;
                if (((C9154R7) obj2).f38483a.f38554a.equals(this.f38770v)) {
                    break;
                }
                it4 = it5;
            }
            C9154R7 c9154r7 = (C9154R7) obj2;
            if (c9154r7 == null) {
                throw new IllegalStateException("Reconnect this library in Sources.");
            }
            C9167T2 c9167t2 = c9154r7.f38483a;
            String str21 = c9167t2.f38556c;
            str = "";
            C12504y c12504y = new C12504y();
            enumC9062H4 = enumC9062H42;
            c12504y.m19782i(null, str21);
            m19777d = c12504y.m19777d();
            EnumC9176U2 enumC9176U2 = EnumC9176U2.f38597o;
            String str22 = this.f38771w;
            str2 = "Movie";
            String str23 = this.f38772x;
            String str24 = c9154r7.f38484b;
            EnumC9176U2 enumC9176U22 = c9167t2.f38555b;
            if (enumC9176U22 == enumC9176U2) {
                int i15 = (str22 == null && AbstractC7049p.m12354c1(str23)) ? 1 : 0;
                C12504y m19791f = m19777d.m19791f();
                str8 = "compile(...)";
                if (AbstractC7049p.m12354c1(str23)) {
                    str9 = "base";
                    if (i15 != 0) {
                        m2345h0 = AbstractC1148q.m2345h0("library", "sections");
                    } else {
                        AbstractC5444k.m9025e(str22);
                        str10 = "data";
                        m2345h0 = AbstractC7056w.m12391I0(str22, "section-", false) ? AbstractC1148q.m2345h0("library", "sections", AbstractC7049p.m12363l1(str22, "section-"), "all") : AbstractC1148q.m2345h0("library", "metadata", str22, "children");
                        it = m2345h0.iterator();
                        while (it.hasNext()) {
                            m19791f.m19774a((String) it.next());
                        }
                        if (i15 == 0) {
                            m19791f.m19776c("X-Plex-Container-Start", String.valueOf(i14));
                            m19791f.m19776c("X-Plex-Container-Size", String.valueOf(60));
                            if (!AbstractC7049p.m12354c1(str23)) {
                                m19791f.m19776c("title", str23);
                                int ordinal = enumC9062H4.ordinal();
                                m19791f.m19776c("type", ordinal != 2 ? ordinal != 3 ? "10" : "2" : "1");
                            }
                        }
                        c9235a72 = C9235a7.f38924a;
                        C12505z m19777d2 = m19791f.m19777d();
                        this.f38765q = m19777d;
                        this.f38766r = c9235a72;
                        this.f38767s = 60;
                        this.f38768t = i15;
                        this.f38769u = 1;
                        m15386a2 = C9235a7.m15386a(m19777d2, enumC9176U22, str24, this);
                        if (m15386a2 != enumC2975a) {
                            i9 = i15;
                            c12505z = m19777d;
                            i10 = 60;
                            JSONObject jSONObject = (JSONObject) m15386a2;
                            if (i9 == 0) {
                            }
                            c9235a72.getClass();
                            AbstractC5444k.m9028h(jSONObject, str10);
                            AbstractC5444k.m9028h(c12505z, str9);
                            JSONObject jSONObject2 = jSONObject.getJSONObject("MediaContainer");
                            optJSONArray = jSONObject2.optJSONArray(!r6 ? "Directory" : "Metadata");
                            if (optJSONArray == null) {
                            }
                            C6434f m6345m0 = AbstractC3487a.m6345m0(0, optJSONArray.length());
                            ArrayList arrayList = new ArrayList();
                            it2 = m6345m0.iterator();
                            while (it2.f25940o) {
                            }
                            i11 = i9;
                            JSONArray jSONArray3 = optJSONArray;
                            boolean z10 = r6;
                            int length = jSONArray3.length() + i14;
                            C9158S2 c9158s2 = new C9158S2((!z10 || jSONArray3.length() <= 0 || (!jSONObject2.has("totalSize") ? jSONArray3.length() >= i10 : length < jSONObject2.optInt("totalSize"))) ? null : Integer.valueOf(length), arrayList);
                            if (i11 != 0) {
                            }
                        }
                    }
                } else {
                    m2345h0 = AbstractC1148q.m2345h0("library", "all");
                    str9 = "base";
                }
                str10 = "data";
                it = m2345h0.iterator();
                while (it.hasNext()) {
                }
                if (i15 == 0) {
                }
                c9235a72 = C9235a7.f38924a;
                C12505z m19777d22 = m19791f.m19777d();
                this.f38765q = m19777d;
                this.f38766r = c9235a72;
                this.f38767s = 60;
                this.f38768t = i15;
                this.f38769u = 1;
                m15386a2 = C9235a7.m15386a(m19777d22, enumC9176U22, str24, this);
                if (m15386a2 != enumC2975a) {
                }
            } else {
                str3 = "compile(...)";
                str4 = "base";
                str5 = "data";
                C12504y m19791f2 = m19777d.m19791f();
                m19791f2.m19774a("Users");
                m19791f2.m19774a(c9167t2.f38558e);
                str6 = "Items";
                m19791f2.m19774a(str6);
                m19791f2.m19776c("StartIndex", String.valueOf(i14));
                m19791f2.m19776c("Limit", String.valueOf(60));
                m19791f2.m19776c("Fields", "Artists,MediaSources,CollectionType");
                m19791f2.m19776c("SortBy", "SortName");
                m19791f2.m19776c("SortOrder", "Ascending");
                if (str22 != null) {
                    m19791f2.m19776c("ParentId", str22);
                }
                if (str22 == null || !AbstractC7049p.m12354c1(str23)) {
                    int ordinal2 = enumC9062H4.ordinal();
                    String str25 = ordinal2 != 2 ? ordinal2 != 3 ? ordinal2 != 7 ? "MusicAlbum,Audio" : "AudioBook,MusicAlbum,Audio" : "Series" : str2;
                    str7 = "true";
                    m19791f2.m19776c("Recursive", str7);
                    m19791f2.m19776c("IncludeItemTypes", str25);
                    if (!AbstractC7049p.m12354c1(str23)) {
                        m19791f2.m19776c("SearchTerm", str23);
                    }
                } else {
                    str7 = "true";
                }
                C9235a7 c9235a73 = C9235a7.f38924a;
                C12505z m19777d3 = m19791f2.m19777d();
                this.f38765q = m19777d;
                this.f38766r = c9235a73;
                i8 = 60;
                this.f38767s = 60;
                this.f38769u = 2;
                m15386a = C9235a7.m15386a(m19777d3, enumC9176U22, str24, this);
                if (m15386a != enumC2975a) {
                    c9235a7 = c9235a73;
                    JSONObject jSONObject3 = (JSONObject) m15386a;
                    c9235a7.getClass();
                    AbstractC5444k.m9028h(jSONObject3, str5);
                    AbstractC5444k.m9028h(m19777d, str4);
                    jSONArray2 = jSONObject3.getJSONArray(str6);
                    C6434f m6345m02 = AbstractC3487a.m6345m0(0, jSONArray2.length());
                    ArrayList arrayList2 = new ArrayList();
                    it3 = m6345m02.iterator();
                    while (it3.f25940o) {
                    }
                    int length2 = jSONArray2.length() + i14;
                    Integer valueOf = Integer.valueOf(length2);
                    if (jSONArray2.length() > 0) {
                    }
                    valueOf = null;
                    return new C9158S2(valueOf, arrayList2);
                }
            }
            return enumC2975a;
        }
        if (i13 != 1) {
            if (i13 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i16 = this.f38767s;
            c9235a7 = this.f38766r;
            m19777d = this.f38765q;
            AbstractC4759u.m7881Y(obj);
            i8 = i16;
            str7 = "true";
            str2 = "Movie";
            str6 = "Items";
            str = "";
            str3 = "compile(...)";
            str4 = "base";
            str5 = "data";
            m15386a = obj;
            JSONObject jSONObject32 = (JSONObject) m15386a;
            c9235a7.getClass();
            AbstractC5444k.m9028h(jSONObject32, str5);
            AbstractC5444k.m9028h(m19777d, str4);
            jSONArray2 = jSONObject32.getJSONArray(str6);
            C6434f m6345m022 = AbstractC3487a.m6345m0(0, jSONArray2.length());
            ArrayList arrayList22 = new ArrayList();
            it3 = m6345m022.iterator();
            while (it3.f25940o) {
                JSONObject optJSONObject3 = jSONArray2.optJSONObject(it3.mo2221a());
                if (optJSONObject3 != null) {
                    String optString4 = optJSONObject3.optString("Id");
                    AbstractC5444k.m9025e(optString4);
                    Pattern compile2 = Pattern.compile("[A-Za-z0-9_-]+");
                    AbstractC5444k.m9027g(compile2, str3);
                    if (!compile2.matcher(optString4).matches()) {
                        optString4 = null;
                    }
                    if (optString4 != null) {
                        String optString5 = optJSONObject3.optString("Type");
                        boolean z11 = optJSONObject3.optBoolean("IsFolder") || AbstractC1130L.m2244W("CollectionFolder", "MusicAlbum", "MusicArtist", "Series", "Season", "Folder", "BoxSet", "Playlist").contains(optString5);
                        boolean contains = AbstractC1130L.m2244W(str2, "Episode", "Video", "MusicVideo").contains(optString5);
                        boolean contains2 = AbstractC1130L.m2244W("Audio", "AudioBook", "Book").contains(optString5);
                        if (z11 || contains || contains2) {
                            if (z11) {
                                str18 = str;
                            } else {
                                C12504y m19791f3 = m19777d.m19791f();
                                m19791f3.m19774a(contains ? "Videos" : "Audio");
                                m19791f3.m19774a(optString4);
                                m19791f3.m19774a("stream");
                                m19791f3.m19776c("static", str7);
                                str18 = m19791f3.m19777d().f52740i;
                            }
                            JSONArray optJSONArray3 = optJSONObject3.optJSONArray("Artists");
                            String optString6 = optJSONArray3 != null ? optJSONArray3.optString(0) : null;
                            if (optString6 == null) {
                                optString6 = str;
                            }
                            if (AbstractC7049p.m12354c1(optString6)) {
                                optString6 = optJSONObject3.optString("SeriesName");
                            }
                            String str26 = optString6;
                            JSONObject optJSONObject4 = optJSONObject3.optJSONObject("ImageTags");
                            String optString7 = optJSONObject4 != null ? optJSONObject4.optString("Primary") : null;
                            if (optString7 == null) {
                                optString7 = str;
                            }
                            if (optString7.length() == 0) {
                                str19 = str;
                            } else {
                                C12504y m19791f4 = m19777d.m19791f();
                                m19791f4.m19774a(str6);
                                m19791f4.m19774a(optString4);
                                m19791f4.m19775b("Images/Primary");
                                m19791f4.m19776c("maxWidth", "640");
                                m19791f4.m19776c("tag", optString7);
                                str19 = m19791f4.m19777d().f52740i;
                            }
                            String optString8 = optJSONObject3.optString("Name");
                            if (!AbstractC7049p.m12354c1(optString8)) {
                                AbstractC5444k.m9025e(str26);
                                AbstractC5444k.m9025e(optString5);
                                c9141q22 = new C9141Q2(optString4, optString8, str26, z11, str18, str19, optString5);
                                if (c9141q22 == null) {
                                    arrayList22.add(c9141q22);
                                }
                            }
                        }
                    }
                }
                c9141q22 = null;
                if (c9141q22 == null) {
                }
            }
            int length22 = jSONArray2.length() + i14;
            Integer valueOf2 = Integer.valueOf(length22);
            if (jSONArray2.length() > 0 || (!jSONObject32.has("TotalRecordCount") ? jSONArray2.length() < i8 : length22 >= jSONObject32.optInt("TotalRecordCount"))) {
                valueOf2 = null;
            }
            return new C9158S2(valueOf2, arrayList22);
        }
        i9 = this.f38768t;
        i10 = this.f38767s;
        C9235a7 c9235a74 = this.f38766r;
        C12505z c12505z2 = this.f38765q;
        AbstractC4759u.m7881Y(obj);
        c12505z = c12505z2;
        str = "";
        str8 = "compile(...)";
        str9 = "base";
        str10 = "data";
        enumC9062H4 = enumC9062H42;
        c9235a72 = c9235a74;
        m15386a2 = obj;
        JSONObject jSONObject4 = (JSONObject) m15386a2;
        boolean z12 = i9 == 0;
        c9235a72.getClass();
        AbstractC5444k.m9028h(jSONObject4, str10);
        AbstractC5444k.m9028h(c12505z, str9);
        JSONObject jSONObject22 = jSONObject4.getJSONObject("MediaContainer");
        optJSONArray = jSONObject22.optJSONArray(!z12 ? "Directory" : "Metadata");
        if (optJSONArray == null) {
            optJSONArray = new JSONArray();
        }
        C6434f m6345m03 = AbstractC3487a.m6345m0(0, optJSONArray.length());
        ArrayList arrayList3 = new ArrayList();
        it2 = m6345m03.iterator();
        while (it2.f25940o) {
            JSONObject optJSONObject5 = optJSONArray.optJSONObject(it2.mo2221a());
            if (optJSONObject5 == null) {
                i12 = i9;
                jSONArray = optJSONArray;
                z8 = z12;
                c6433e = it2;
                str14 = str20;
                str13 = str8;
            } else {
                String optString9 = optJSONObject5.optString(z12 ? "key" : "ratingKey");
                AbstractC5444k.m9025e(optString9);
                i12 = i9;
                Pattern compile3 = Pattern.compile("[0-9]+");
                c6433e = it2;
                str13 = str8;
                AbstractC5444k.m9027g(compile3, str13);
                if (!compile3.matcher(optString9).matches()) {
                    optString9 = null;
                }
                if (optString9 == null) {
                    jSONArray = optJSONArray;
                    z8 = z12;
                    str14 = str20;
                } else {
                    String optString10 = optJSONObject5.optString(str20);
                    jSONArray = optJSONArray;
                    if (z12) {
                        z8 = z12;
                        str14 = str20;
                    } else {
                        z8 = z12;
                        str14 = str20;
                        if (AbstractC1130L.m2244W("track", "episode", "movie", "clip").contains(optString10)) {
                            z9 = true;
                            JSONArray optJSONArray4 = optJSONObject5.optJSONArray("Media");
                            optString = (optJSONArray4 != null || (optJSONObject = optJSONArray4.optJSONObject(0)) == null || (optJSONArray2 = optJSONObject.optJSONArray("Part")) == null || (optJSONObject2 = optJSONArray2.optJSONObject(0)) == null) ? null : optJSONObject2.optString("key");
                            if (optString == null) {
                                optString = str;
                            }
                            if (AbstractC7056w.m12391I0(optString, "/library/parts/", false)) {
                                C12505z m19796k = c12505z.m19796k(AbstractC7049p.m12363l1(optString, "/"));
                                if (m19796k != null) {
                                    C9235a7 c9235a75 = C9235a7.f38924a;
                                    if (!C9235a7.m15389f(c12505z, m19796k)) {
                                        m19796k = null;
                                    }
                                    if (m19796k != null) {
                                        str17 = m19796k.f52740i;
                                        if (str17 != null) {
                                            str15 = str17;
                                            if (z9 || str15.length() != 0) {
                                                optString2 = optJSONObject5.optString("thumb");
                                                AbstractC5444k.m9025e(optString2);
                                                compile = Pattern.compile("/library/metadata/[0-9]+/thumb(?:/[0-9]+)?");
                                                AbstractC5444k.m9027g(compile, str13);
                                                if (compile.matcher(optString2).matches()) {
                                                    C12505z m19796k2 = c12505z.m19796k(AbstractC7049p.m12363l1(optString2, "/"));
                                                    String str27 = m19796k2 != null ? m19796k2.f52740i : null;
                                                    if (str27 != null) {
                                                        str16 = str27;
                                                        if (z8) {
                                                            optString9 = "section-".concat(optString9);
                                                        }
                                                        String str28 = optString9;
                                                        optString3 = optJSONObject5.optString("title");
                                                        if (!AbstractC7049p.m12354c1(optString3)) {
                                                            String optString11 = optJSONObject5.optString("grandparentTitle");
                                                            AbstractC5444k.m9027g(optString11, "optString(...)");
                                                            AbstractC5444k.m9025e(optString10);
                                                            c9141q2 = new C9141Q2(str28, optString3, optString11, !z9, str15, str16, optString10);
                                                            if (c9141q2 == null) {
                                                                arrayList3.add(c9141q2);
                                                            }
                                                            i9 = i12;
                                                            str8 = str13;
                                                            it2 = c6433e;
                                                            optJSONArray = jSONArray;
                                                            z12 = z8;
                                                            str20 = str14;
                                                        }
                                                    }
                                                }
                                                str16 = str;
                                                if (z8) {
                                                }
                                                String str282 = optString9;
                                                optString3 = optJSONObject5.optString("title");
                                                if (!AbstractC7049p.m12354c1(optString3)) {
                                                }
                                            }
                                        }
                                    }
                                }
                                str17 = null;
                                if (str17 != null) {
                                }
                            }
                            str15 = str;
                            if (z9) {
                            }
                            optString2 = optJSONObject5.optString("thumb");
                            AbstractC5444k.m9025e(optString2);
                            compile = Pattern.compile("/library/metadata/[0-9]+/thumb(?:/[0-9]+)?");
                            AbstractC5444k.m9027g(compile, str13);
                            if (compile.matcher(optString2).matches()) {
                            }
                            str16 = str;
                            if (z8) {
                            }
                            String str2822 = optString9;
                            optString3 = optJSONObject5.optString("title");
                            if (!AbstractC7049p.m12354c1(optString3)) {
                            }
                        }
                    }
                    z9 = false;
                    JSONArray optJSONArray42 = optJSONObject5.optJSONArray("Media");
                    if (optJSONArray42 != null) {
                    }
                    if (optString == null) {
                    }
                    if (AbstractC7056w.m12391I0(optString, "/library/parts/", false)) {
                    }
                    str15 = str;
                    if (z9) {
                    }
                    optString2 = optJSONObject5.optString("thumb");
                    AbstractC5444k.m9025e(optString2);
                    compile = Pattern.compile("/library/metadata/[0-9]+/thumb(?:/[0-9]+)?");
                    AbstractC5444k.m9027g(compile, str13);
                    if (compile.matcher(optString2).matches()) {
                    }
                    str16 = str;
                    if (z8) {
                    }
                    String str28222 = optString9;
                    optString3 = optJSONObject5.optString("title");
                    if (!AbstractC7049p.m12354c1(optString3)) {
                    }
                }
            }
            c9141q2 = null;
            if (c9141q2 == null) {
            }
            i9 = i12;
            str8 = str13;
            it2 = c6433e;
            optJSONArray = jSONArray;
            z12 = z8;
            str20 = str14;
        }
        i11 = i9;
        JSONArray jSONArray32 = optJSONArray;
        boolean z102 = z12;
        int length3 = jSONArray32.length() + i14;
        C9158S2 c9158s22 = new C9158S2((!z102 || jSONArray32.length() <= 0 || (!jSONObject22.has("totalSize") ? jSONArray32.length() >= i10 : length3 < jSONObject22.optInt("totalSize"))) ? null : Integer.valueOf(length3), arrayList3);
        if (i11 != 0) {
            return c9158s22;
        }
        ArrayList arrayList4 = new ArrayList();
        int size = arrayList3.size();
        int i17 = 0;
        while (i17 < size) {
            Object obj3 = arrayList3.get(i17);
            i17++;
            C9141Q2 c9141q23 = (C9141Q2) obj3;
            int ordinal3 = enumC9062H4.ordinal();
            if (ordinal3 != 2) {
                if (ordinal3 != 3) {
                    str11 = c9141q23.f38406g;
                    str12 = "artist";
                } else {
                    str11 = c9141q23.f38406g;
                    str12 = "show";
                }
                equals = str11.equals(str12);
            } else {
                equals = c9141q23.f38406g.equals("movie");
            }
            if (equals) {
                arrayList4.add(obj3);
            }
        }
        return new C9158S2(c9158s22.f38504b, arrayList4);
    }
}
