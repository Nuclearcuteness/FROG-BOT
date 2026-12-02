package p121O0;

import p041E6.C0900B;
import p174U3.AbstractC4759u;
import p186V6.InterfaceC5040a;
import p186V6.InterfaceC5042c;
import p186V6.InterfaceC5044e;
import p195W6.AbstractC5458y;
import p195W6.C5447n;
import p249c7.InterfaceC6566e;

/* renamed from: O0.v */
/* loaded from: classes.dex */
public abstract class AbstractC3234v {

    /* renamed from: a */
    public static final /* synthetic */ InterfaceC6566e[] f11684a;

    static {
        C5447n c5447n = new C5447n("stateDescription", "getStateDescription(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;");
        AbstractC5458y.f22114a.getClass();
        f11684a = new InterfaceC6566e[]{c5447n, new C5447n("progressBarRangeInfo", "getProgressBarRangeInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ProgressBarRangeInfo;"), new C5447n("paneTitle", "getPaneTitle(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;"), new C5447n("liveRegion", "getLiveRegion(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C5447n("focused", "getFocused(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C5447n("isContainer", "isContainer(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C5447n("isTraversalGroup", "isTraversalGroup(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C5447n("contentType", "getContentType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/autofill/ContentType;"), new C5447n("contentDataType", "getContentDataType(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C5447n("traversalIndex", "getTraversalIndex(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)F"), new C5447n("horizontalScrollAxisRange", "getHorizontalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;"), new C5447n("verticalScrollAxisRange", "getVerticalScrollAxisRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/ScrollAxisRange;"), new C5447n("role", "getRole(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C5447n("testTag", "getTestTag(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/lang/String;"), new C5447n("textSubstitution", "getTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;"), new C5447n("isShowingTextSubstitution", "isShowingTextSubstitution(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C5447n("editableText", "getEditableText(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/text/AnnotatedString;"), new C5447n("textSelectionRange", "getTextSelectionRange(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)J"), new C5447n("imeAction", "getImeAction(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C5447n("selected", "getSelected(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C5447n("collectionInfo", "getCollectionInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionInfo;"), new C5447n("collectionItemInfo", "getCollectionItemInfo(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/semantics/CollectionItemInfo;"), new C5447n("toggleableState", "getToggleableState(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Landroidx/compose/ui/state/ToggleableState;"), new C5447n("isEditable", "isEditable(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Z"), new C5447n("maxTextLength", "getMaxTextLength(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)I"), new C5447n("customActions", "getCustomActions(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Ljava/util/List;")};
        C3235w c3235w = C3231s.f11656a;
        C3235w c3235w2 = AbstractC3222j.f11596a;
    }

    /* renamed from: a */
    public static final C3235w m5630a(String str) {
        C3235w c3235w = new C3235w(str);
        c3235w.f11687c = true;
        return c3235w;
    }

    /* renamed from: b */
    public static final C3235w m5631b(String str, InterfaceC5044e interfaceC5044e) {
        return new C3235w(str, true, interfaceC5044e);
    }

    /* renamed from: c */
    public static final void m5632c(C3223k c3223k) {
        C3235w c3235w = C3231s.f11656a;
        c3223k.m5610h(C3231s.f11664i, C0900B.f3255a);
    }

    /* renamed from: d */
    public static void m5633d(C3223k c3223k, InterfaceC5042c interfaceC5042c) {
        c3223k.m5610h(AbstractC3222j.f11596a, new C3213a(null, interfaceC5042c));
    }

    /* renamed from: e */
    public static final void m5634e(C3223k c3223k, String str, InterfaceC5040a interfaceC5040a) {
        c3223k.m5610h(AbstractC3222j.f11597b, new C3213a(str, interfaceC5040a));
    }

    /* renamed from: f */
    public static final void m5635f(C3223k c3223k, String str) {
        C3235w c3235w = C3231s.f11656a;
        c3223k.m5610h(C3231s.f11656a, AbstractC4759u.m7871M(str));
    }

    /* renamed from: g */
    public static final void m5636g(C3223k c3223k) {
        C3235w c3235w = C3231s.f11665j;
        InterfaceC6566e interfaceC6566e = f11684a[3];
        c3235w.m5642a(c3223k, new C3218f());
    }

    /* renamed from: h */
    public static final void m5637h(C3223k c3223k, String str) {
        C3235w c3235w = C3231s.f11659d;
        InterfaceC6566e interfaceC6566e = f11684a[2];
        c3235w.m5642a(c3223k, str);
    }

    /* renamed from: i */
    public static final void m5638i(C3223k c3223k, C3219g c3219g) {
        C3235w c3235w = C3231s.f11658c;
        InterfaceC6566e interfaceC6566e = f11684a[1];
        c3235w.m5642a(c3223k, c3219g);
    }

    /* renamed from: j */
    public static final void m5639j(C3223k c3223k, int i8) {
        C3235w c3235w = C3231s.f11674s;
        InterfaceC6566e interfaceC6566e = f11684a[12];
        c3235w.m5642a(c3223k, new C3220h(i8));
    }

    /* renamed from: k */
    public static final void m5640k(C3223k c3223k, String str) {
        C3235w c3235w = C3231s.f11657b;
        InterfaceC6566e interfaceC6566e = f11684a[0];
        c3235w.m5642a(c3223k, str);
    }

    /* renamed from: l */
    public static final void m5641l(C3223k c3223k) {
        C3235w c3235w = C3231s.f11667l;
        InterfaceC6566e interfaceC6566e = f11684a[6];
        c3235w.m5642a(c3223k, Boolean.TRUE);
    }
}
