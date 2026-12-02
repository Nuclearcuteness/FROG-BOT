package p355o5;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.regex.Pattern;
import p247c4.AbstractC6513v;
import p347n5.C10296b;

/* renamed from: o5.a */
/* loaded from: classes3.dex */
public final class C10350a {

    /* renamed from: c */
    public static final String f44199c;

    /* renamed from: d */
    public static final Set f44200d;

    /* renamed from: e */
    public static final C10350a f44201e;

    /* renamed from: a */
    public final String f44202a;

    /* renamed from: b */
    public final String f44203b;

    static {
        String m11400E = AbstractC6513v.m11400E("hts/frbslgiggolai.o/0clgbthfra=snpoo", "tp:/ieaeogn.ogepscmvc/o/ac?omtjo_rt3");
        f44199c = m11400E;
        AbstractC6513v.m11400E("hts/frbslgigp.ogepscmv/ieo/eaybtho", "tp:/ieaeogn-agolai.o/1frlglgc/aclg");
        AbstractC6513v.m11400E("AzSCki82AwsLzKd5O8zo", "IayckHiZRO1EFl1aGoK");
        f44200d = Collections.unmodifiableSet(new HashSet(Arrays.asList(new C10296b("proto"), new C10296b("json"))));
        f44201e = new C10350a(m11400E, null);
    }

    public C10350a(String str, String str2) {
        this.f44202a = str;
        this.f44203b = str2;
    }

    /* renamed from: a */
    public static C10350a m16577a(byte[] bArr) {
        String str = new String(bArr, Charset.forName("UTF-8"));
        if (!str.startsWith("1$")) {
            throw new IllegalArgumentException("Version marker missing from extras");
        }
        String[] split = str.substring(2).split(Pattern.quote("\\"), 2);
        if (split.length != 2) {
            throw new IllegalArgumentException("Extra is not a valid encoded LegacyFlgDestination");
        }
        String str2 = split[0];
        if (str2.isEmpty()) {
            throw new IllegalArgumentException("Missing endpoint in CCTDestination extras");
        }
        String str3 = split[1];
        if (str3.isEmpty()) {
            str3 = null;
        }
        return new C10350a(str2, str3);
    }
}
