package com.anilili.data.model;

import java.util.List;
import p195W6.AbstractC5444k;

/* loaded from: classes3.dex */
public final class ContentAdvisory {
    public static final int $stable = 8;
    private final boolean isAdult;
    private final List<String> labels;

    public ContentAdvisory(boolean z8, List<String> list) {
        AbstractC5444k.m9028h(list, "labels");
        this.isAdult = z8;
        this.labels = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ContentAdvisory copy$default(ContentAdvisory contentAdvisory, boolean z8, List list, int i8, Object obj) {
        if ((i8 & 1) != 0) {
            z8 = contentAdvisory.isAdult;
        }
        if ((i8 & 2) != 0) {
            list = contentAdvisory.labels;
        }
        return contentAdvisory.copy(z8, list);
    }

    public final boolean component1() {
        return this.isAdult;
    }

    public final List<String> component2() {
        return this.labels;
    }

    public final ContentAdvisory copy(boolean z8, List<String> list) {
        AbstractC5444k.m9028h(list, "labels");
        return new ContentAdvisory(z8, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ContentAdvisory)) {
            return false;
        }
        ContentAdvisory contentAdvisory = (ContentAdvisory) obj;
        return this.isAdult == contentAdvisory.isAdult && AbstractC5444k.m9023c(this.labels, contentAdvisory.labels);
    }

    public final List<String> getLabels() {
        return this.labels;
    }

    public int hashCode() {
        return this.labels.hashCode() + ((this.isAdult ? 1231 : 1237) * 31);
    }

    public final boolean isAdult() {
        return this.isAdult;
    }

    public String toString() {
        return "ContentAdvisory(isAdult=" + this.isAdult + ", labels=" + this.labels + ")";
    }
}
