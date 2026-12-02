package p313j7;

import p293h7.InterfaceC7689k;
import p340m7.AbstractC10203a;
import p340m7.AbstractC10218p;
import p340m7.C10225w;

/* renamed from: j7.g */
/* loaded from: classes.dex */
public abstract class AbstractC8949g {

    /* renamed from: a */
    public static final C8955m f37492a = new C8955m(-1, null, null, 0);

    /* renamed from: b */
    public static final int f37493b = AbstractC10203a.m16309j(32, 12, "kotlinx.coroutines.bufferedChannel.segmentSize");

    /* renamed from: c */
    public static final int f37494c = AbstractC10203a.m16309j(10000, 12, "kotlinx.coroutines.bufferedChannel.expandBufferCompletionWaitIterations");

    /* renamed from: d */
    public static final C10225w f37495d = new C10225w("BUFFERED");

    /* renamed from: e */
    public static final C10225w f37496e = new C10225w("SHOULD_BUFFER");

    /* renamed from: f */
    public static final C10225w f37497f = new C10225w("S_RESUMING_BY_RCV");

    /* renamed from: g */
    public static final C10225w f37498g = new C10225w("RESUMING_BY_EB");

    /* renamed from: h */
    public static final C10225w f37499h = new C10225w("POISONED");

    /* renamed from: i */
    public static final C10225w f37500i = new C10225w("DONE_RCV");

    /* renamed from: j */
    public static final C10225w f37501j = new C10225w("INTERRUPTED_SEND");

    /* renamed from: k */
    public static final C10225w f37502k = new C10225w("INTERRUPTED_RCV");

    /* renamed from: l */
    public static final C10225w f37503l = new C10225w("CHANNEL_CLOSED");

    /* renamed from: m */
    public static final C10225w f37504m = new C10225w("SUSPEND");

    /* renamed from: n */
    public static final C10225w f37505n = new C10225w("SUSPEND_NO_WAITER");

    /* renamed from: o */
    public static final C10225w f37506o = new C10225w("FAILED");

    /* renamed from: p */
    public static final C10225w f37507p = new C10225w("NO_RECEIVE_RESULT");

    /* renamed from: q */
    public static final C10225w f37508q = new C10225w("CLOSE_HANDLER_CLOSED");

    /* renamed from: r */
    public static final C10225w f37509r = new C10225w("CLOSE_HANDLER_INVOKED");

    /* renamed from: s */
    public static final C10225w f37510s = new C10225w("NO_CLOSE_CAUSE");

    /* renamed from: a */
    public static final boolean m14950a(InterfaceC7689k interfaceC7689k, Object obj, AbstractC10218p abstractC10218p) {
        C10225w mo13293r = interfaceC7689k.mo13293r(obj, abstractC10218p);
        if (mo13293r == null) {
            return false;
        }
        interfaceC7689k.mo13294x(mo13293r);
        return true;
    }
}
