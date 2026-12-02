package p150R4;

import p188W.C5115V0;
import p195W6.AbstractC5444k;
import p304j$.time.format.DateTimeFormatter;

/* renamed from: R4.U2 */
/* loaded from: classes.dex */
public abstract class AbstractC3836U2 {

    /* renamed from: a */
    public static final DateTimeFormatter f13937a;

    /* renamed from: b */
    public static final DateTimeFormatter f13938b;

    /* renamed from: c */
    public static final C5115V0 f13939c;

    /* renamed from: d */
    public static final C5115V0 f13940d;

    static {
        DateTimeFormatter ofPattern = DateTimeFormatter.ofPattern("h:mm a");
        AbstractC5444k.m9027g(ofPattern, "ofPattern(...)");
        f13937a = ofPattern;
        DateTimeFormatter ofPattern2 = DateTimeFormatter.ofPattern("HH:mm");
        AbstractC5444k.m9027g(ofPattern2, "ofPattern(...)");
        f13938b = ofPattern2;
        f13939c = new C5115V0(new C3829T(4));
        f13940d = new C5115V0(new C3829T(5));
    }

    /* renamed from: a */
    public static final C5115V0 m7058a() {
        return f13940d;
    }
}
