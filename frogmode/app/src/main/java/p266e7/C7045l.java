package p266e7;

import java.util.List;
import java.util.regex.Matcher;
import p050F6.C1127I;
import p129P.AbstractC3487a;
import p129P.AbstractC3488b;
import p195W6.AbstractC5444k;
import p241b7.C6434f;

/* renamed from: e7.l */
/* loaded from: classes.dex */
public final class C7045l {

    /* renamed from: a */
    public final Matcher f28383a;

    /* renamed from: b */
    public final CharSequence f28384b;

    /* renamed from: c */
    public final C7044k f28385c;

    /* renamed from: d */
    public C1127I f28386d;

    public C7045l(Matcher matcher, CharSequence charSequence) {
        AbstractC5444k.m9028h(charSequence, "input");
        this.f28383a = matcher;
        this.f28384b = charSequence;
        this.f28385c = new C7044k(this);
    }

    /* renamed from: a */
    public final List m12317a() {
        if (this.f28386d == null) {
            this.f28386d = new C1127I(this);
        }
        C1127I c1127i = this.f28386d;
        AbstractC5444k.m9025e(c1127i);
        return c1127i;
    }

    /* renamed from: b */
    public final C6434f m12318b() {
        Matcher matcher = this.f28383a;
        return AbstractC3487a.m6345m0(matcher.start(), matcher.end());
    }

    /* renamed from: c */
    public final String m12319c() {
        String group = this.f28383a.group();
        AbstractC5444k.m9027g(group, "group(...)");
        return group;
    }

    /* renamed from: d */
    public final C7045l m12320d() {
        Matcher matcher = this.f28383a;
        int end = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = this.f28384b;
        if (end > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        AbstractC5444k.m9027g(matcher2, "matcher(...)");
        return AbstractC3488b.m6403k(matcher2, end, charSequence);
    }
}
