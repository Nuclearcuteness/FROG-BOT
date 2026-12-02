package p182V2;

import java.util.List;
import java.util.Map;
import p129P.AbstractC3489c;
import p159S4.AbstractC4069E1;
import p172U1.C4664O;
import p172U1.C4711s;
import p172U1.InterfaceC4666Q;
import p199X1.AbstractC5622e;
import p304j$.util.Objects;

/* renamed from: V2.b */
/* loaded from: classes3.dex */
public final class C4893b implements InterfaceC4666Q {

    /* renamed from: a */
    public final int f19572a;

    /* renamed from: b */
    public final String f19573b;

    /* renamed from: c */
    public final String f19574c;

    /* renamed from: d */
    public final String f19575d;

    /* renamed from: e */
    public final boolean f19576e;

    /* renamed from: f */
    public final int f19577f;

    public C4893b(int i8, int i9, String str, String str2, String str3, boolean z8) {
        AbstractC3489c.m6489z(i9 == -1 || i9 > 0);
        this.f19572a = i8;
        this.f19573b = str;
        this.f19574c = str2;
        this.f19575d = str3;
        this.f19576e = z8;
        this.f19577f = i9;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0055  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4893b m8152d(Map map) {
        boolean z8;
        int i8;
        List list;
        String str;
        List list2;
        String str2;
        List list3;
        String str3;
        List list4;
        boolean z9;
        List list5;
        int i9;
        int i10;
        List list6 = (List) map.get("icy-br");
        boolean z10 = true;
        int i11 = -1;
        if (list6 != null) {
            String str4 = (String) list6.get(0);
            try {
                i10 = Integer.parseInt(str4) * 1000;
                if (i10 > 0) {
                    z8 = true;
                } else {
                    try {
                        AbstractC5622e.m9364k("IcyHeaders", "Invalid bitrate: " + str4);
                        z8 = false;
                        i10 = -1;
                    } catch (NumberFormatException unused) {
                        AbstractC4069E1.m7236v("Invalid bitrate header: ", str4, "IcyHeaders");
                        i8 = i10;
                        z8 = false;
                        list = (List) map.get("icy-genre");
                        if (list == null) {
                        }
                        list2 = (List) map.get("icy-name");
                        if (list2 == null) {
                        }
                        list3 = (List) map.get("icy-url");
                        if (list3 == null) {
                        }
                        list4 = (List) map.get("icy-pub");
                        if (list4 == null) {
                        }
                        list5 = (List) map.get("icy-metaint");
                        if (list5 == null) {
                        }
                        if (z8) {
                        }
                    }
                }
                i8 = i10;
            } catch (NumberFormatException unused2) {
                i10 = -1;
            }
        } else {
            z8 = false;
            i8 = -1;
        }
        list = (List) map.get("icy-genre");
        if (list == null) {
            str = (String) list.get(0);
            z8 = true;
        } else {
            str = null;
        }
        list2 = (List) map.get("icy-name");
        if (list2 == null) {
            str2 = (String) list2.get(0);
            z8 = true;
        } else {
            str2 = null;
        }
        list3 = (List) map.get("icy-url");
        if (list3 == null) {
            str3 = (String) list3.get(0);
            z8 = true;
        } else {
            str3 = null;
        }
        list4 = (List) map.get("icy-pub");
        if (list4 == null) {
            z9 = ((String) list4.get(0)).equals("1");
            z8 = true;
        } else {
            z9 = false;
        }
        list5 = (List) map.get("icy-metaint");
        if (list5 == null) {
            String str5 = (String) list5.get(0);
            try {
                int parseInt = Integer.parseInt(str5);
                if (parseInt > 0) {
                    i11 = parseInt;
                } else {
                    try {
                        AbstractC5622e.m9364k("IcyHeaders", "Invalid metadata interval: " + str5);
                        z10 = z8;
                    } catch (NumberFormatException unused3) {
                        i11 = parseInt;
                        AbstractC4069E1.m7236v("Invalid metadata interval: ", str5, "IcyHeaders");
                        i9 = i11;
                        if (z8) {
                        }
                    }
                }
                z8 = z10;
            } catch (NumberFormatException unused4) {
            }
            i9 = i11;
        } else {
            i9 = -1;
        }
        if (z8) {
            return new C4893b(i8, i9, str, str2, str3, z9);
        }
        return null;
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: a */
    public final void mo7207a(C4664O c4664o) {
        String str = this.f19574c;
        if (str != null) {
            c4664o.f18133F = str;
        }
        String str2 = this.f19573b;
        if (str2 != null) {
            c4664o.f18131D = str2;
        }
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: b */
    public final /* synthetic */ C4711s mo7208b() {
        return null;
    }

    @Override // p172U1.InterfaceC4666Q
    /* renamed from: c */
    public final /* synthetic */ byte[] mo7209c() {
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C4893b.class == obj.getClass()) {
            C4893b c4893b = (C4893b) obj;
            if (this.f19572a == c4893b.f19572a && Objects.equals(this.f19573b, c4893b.f19573b) && Objects.equals(this.f19574c, c4893b.f19574c) && Objects.equals(this.f19575d, c4893b.f19575d) && this.f19576e == c4893b.f19576e && this.f19577f == c4893b.f19577f) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i8 = (527 + this.f19572a) * 31;
        String str = this.f19573b;
        int hashCode = (i8 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f19574c;
        int hashCode2 = (hashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f19575d;
        return ((((hashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + (this.f19576e ? 1 : 0)) * 31) + this.f19577f;
    }

    public final String toString() {
        return "IcyHeaders: name=\"" + this.f19574c + "\", genre=\"" + this.f19573b + "\", bitrate=" + this.f19572a + ", metadataInterval=" + this.f19577f;
    }
}
