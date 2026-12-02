package p266e7;

import java.nio.charset.Charset;
import p195W6.AbstractC5444k;

/* renamed from: e7.a */
/* loaded from: classes.dex */
public abstract class AbstractC7034a {

    /* renamed from: a */
    public static final Charset f28352a;

    /* renamed from: b */
    public static final Charset f28353b;

    /* renamed from: c */
    public static final Charset f28354c;

    /* renamed from: d */
    public static volatile Charset f28355d;

    /* renamed from: e */
    public static volatile Charset f28356e;

    static {
        Charset forName = Charset.forName("UTF-8");
        AbstractC5444k.m9027g(forName, "forName(...)");
        f28352a = forName;
        AbstractC5444k.m9027g(Charset.forName("UTF-16"), "forName(...)");
        AbstractC5444k.m9027g(Charset.forName("UTF-16BE"), "forName(...)");
        AbstractC5444k.m9027g(Charset.forName("UTF-16LE"), "forName(...)");
        Charset forName2 = Charset.forName("US-ASCII");
        AbstractC5444k.m9027g(forName2, "forName(...)");
        f28353b = forName2;
        Charset forName3 = Charset.forName("ISO-8859-1");
        AbstractC5444k.m9027g(forName3, "forName(...)");
        f28354c = forName3;
    }
}
