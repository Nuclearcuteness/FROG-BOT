package p166T3;

import java.util.Set;
import java.util.UUID;
import p195W6.AbstractC5444k;
import p247c4.C6510s;

/* renamed from: T3.M */
/* loaded from: classes.dex */
public abstract class AbstractC4497M {

    /* renamed from: a */
    public final UUID f17412a;

    /* renamed from: b */
    public final C6510s f17413b;

    /* renamed from: c */
    public final Set f17414c;

    public AbstractC4497M(UUID uuid, C6510s c6510s, Set set) {
        AbstractC5444k.m9028h(uuid, "id");
        AbstractC5444k.m9028h(c6510s, "workSpec");
        AbstractC5444k.m9028h(set, "tags");
        this.f17412a = uuid;
        this.f17413b = c6510s;
        this.f17414c = set;
    }
}
