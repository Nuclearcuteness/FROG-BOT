package p364p5;

import p188W.AbstractC5147m;

/* renamed from: p5.h */
/* loaded from: classes3.dex */
public final class C10630h extends AbstractC10623a {

    /* renamed from: a */
    public final Integer f45337a;

    /* renamed from: b */
    public final String f45338b;

    /* renamed from: c */
    public final String f45339c;

    /* renamed from: d */
    public final String f45340d;

    /* renamed from: e */
    public final String f45341e;

    /* renamed from: f */
    public final String f45342f;

    /* renamed from: g */
    public final String f45343g;

    /* renamed from: h */
    public final String f45344h;

    /* renamed from: i */
    public final String f45345i;

    /* renamed from: j */
    public final String f45346j;

    /* renamed from: k */
    public final String f45347k;

    /* renamed from: l */
    public final String f45348l;

    public C10630h(Integer num, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11) {
        this.f45337a = num;
        this.f45338b = str;
        this.f45339c = str2;
        this.f45340d = str3;
        this.f45341e = str4;
        this.f45342f = str5;
        this.f45343g = str6;
        this.f45344h = str7;
        this.f45345i = str8;
        this.f45346j = str9;
        this.f45347k = str10;
        this.f45348l = str11;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC10623a) {
            AbstractC10623a abstractC10623a = (AbstractC10623a) obj;
            Integer num = this.f45337a;
            if (num != null ? num.equals(((C10630h) abstractC10623a).f45337a) : ((C10630h) abstractC10623a).f45337a == null) {
                String str = this.f45338b;
                if (str != null ? str.equals(((C10630h) abstractC10623a).f45338b) : ((C10630h) abstractC10623a).f45338b == null) {
                    String str2 = this.f45339c;
                    if (str2 != null ? str2.equals(((C10630h) abstractC10623a).f45339c) : ((C10630h) abstractC10623a).f45339c == null) {
                        String str3 = this.f45340d;
                        if (str3 != null ? str3.equals(((C10630h) abstractC10623a).f45340d) : ((C10630h) abstractC10623a).f45340d == null) {
                            String str4 = this.f45341e;
                            if (str4 != null ? str4.equals(((C10630h) abstractC10623a).f45341e) : ((C10630h) abstractC10623a).f45341e == null) {
                                String str5 = this.f45342f;
                                if (str5 != null ? str5.equals(((C10630h) abstractC10623a).f45342f) : ((C10630h) abstractC10623a).f45342f == null) {
                                    String str6 = this.f45343g;
                                    if (str6 != null ? str6.equals(((C10630h) abstractC10623a).f45343g) : ((C10630h) abstractC10623a).f45343g == null) {
                                        String str7 = this.f45344h;
                                        if (str7 != null ? str7.equals(((C10630h) abstractC10623a).f45344h) : ((C10630h) abstractC10623a).f45344h == null) {
                                            String str8 = this.f45345i;
                                            if (str8 != null ? str8.equals(((C10630h) abstractC10623a).f45345i) : ((C10630h) abstractC10623a).f45345i == null) {
                                                String str9 = this.f45346j;
                                                if (str9 != null ? str9.equals(((C10630h) abstractC10623a).f45346j) : ((C10630h) abstractC10623a).f45346j == null) {
                                                    String str10 = this.f45347k;
                                                    if (str10 != null ? str10.equals(((C10630h) abstractC10623a).f45347k) : ((C10630h) abstractC10623a).f45347k == null) {
                                                        String str11 = this.f45348l;
                                                        if (str11 != null ? str11.equals(((C10630h) abstractC10623a).f45348l) : ((C10630h) abstractC10623a).f45348l == null) {
                                                            return true;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        Integer num = this.f45337a;
        int hashCode = ((num == null ? 0 : num.hashCode()) ^ 1000003) * 1000003;
        String str = this.f45338b;
        int hashCode2 = (hashCode ^ (str == null ? 0 : str.hashCode())) * 1000003;
        String str2 = this.f45339c;
        int hashCode3 = (hashCode2 ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.f45340d;
        int hashCode4 = (hashCode3 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        String str4 = this.f45341e;
        int hashCode5 = (hashCode4 ^ (str4 == null ? 0 : str4.hashCode())) * 1000003;
        String str5 = this.f45342f;
        int hashCode6 = (hashCode5 ^ (str5 == null ? 0 : str5.hashCode())) * 1000003;
        String str6 = this.f45343g;
        int hashCode7 = (hashCode6 ^ (str6 == null ? 0 : str6.hashCode())) * 1000003;
        String str7 = this.f45344h;
        int hashCode8 = (hashCode7 ^ (str7 == null ? 0 : str7.hashCode())) * 1000003;
        String str8 = this.f45345i;
        int hashCode9 = (hashCode8 ^ (str8 == null ? 0 : str8.hashCode())) * 1000003;
        String str9 = this.f45346j;
        int hashCode10 = (hashCode9 ^ (str9 == null ? 0 : str9.hashCode())) * 1000003;
        String str10 = this.f45347k;
        int hashCode11 = (hashCode10 ^ (str10 == null ? 0 : str10.hashCode())) * 1000003;
        String str11 = this.f45348l;
        return (str11 != null ? str11.hashCode() : 0) ^ hashCode11;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AndroidClientInfo{sdkVersion=");
        sb.append(this.f45337a);
        sb.append(", model=");
        sb.append(this.f45338b);
        sb.append(", hardware=");
        sb.append(this.f45339c);
        sb.append(", device=");
        sb.append(this.f45340d);
        sb.append(", product=");
        sb.append(this.f45341e);
        sb.append(", osBuild=");
        sb.append(this.f45342f);
        sb.append(", manufacturer=");
        sb.append(this.f45343g);
        sb.append(", fingerprint=");
        sb.append(this.f45344h);
        sb.append(", locale=");
        sb.append(this.f45345i);
        sb.append(", country=");
        sb.append(this.f45346j);
        sb.append(", mccMnc=");
        sb.append(this.f45347k);
        sb.append(", applicationBuild=");
        return AbstractC5147m.m8448s(sb, this.f45348l, "}");
    }
}
