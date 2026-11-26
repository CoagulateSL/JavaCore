package net.coagulate.Core.HTML.Elements;

import net.coagulate.Core.HTML.Container;
import net.coagulate.Core.HTML.TagPair;

public class TableRow extends TagPair {
	@Override
	public String tag() {
		return "tr";
	}

	public TableRow color(String color) {
		if (contents().size()==0) {
			addAttribute("bgcolor", color);
		} else {
			contents().get(contents().size()-1).replaceAttribute("bgcolor",color);
		}
		return this;
	}
	public TableRow rowColor(String color) {
		replaceAttribute("bgcolor", color);
		return this;
	}
	@Override
	public TableRow add(final Container content) {
		data(content);
		return this;
	}
	public Container get(int i) {
		return contents().get(i);
	}
	public TableRow data(final Container content) {
		contents().add(new TableData().add(content));
		return this;
	}
	public TableRow dataR(final Container content) {
		contents().add(new TableData().align("right").add(content));
		return this;
	}
	public TableRow dataR(final Integer content) {
		contents().add(new TableData().align("right").add(content));
		return this;
	}
	public TableRow dataR(final Long content) {
		contents().add(new TableData().align("right").add(content));
		return this;
	}
	public TableRow dataR(final String content) {
		contents().add(new TableData().align("right").add(content));
		return this;
	}
	public TableRow header(final String name) {
		contents().add(new TableHeader(name));
		return this;
	}
	public TableRow header(final String... strings) {
		for (String s:strings) {
			header(s);
		}
		return this;
	}

	public TableRow header(final Container content) {
		contents().add(new TableHeader().add(content));
		return this;
	}
	
	public TableRow alignCell(final String alignment) {
		contents().get(contents().size()-1).alignment(alignment);
		return this;
	}
	
	public TableRow spanCell(final int span) {
		((TableData)(contents().get(contents().size()-1))).span(span);
		return this;
	}
	
	@Override
	public Container add(final String text) {
		data(text);
		return this;
	}
	@Override
	public Container add(final int text) {
		data(text);
		return this;
	}
	@Override
	public Container add(final float text) {
		data(text);
		return this;
	}
	@Override
	public Container add(final double text) {
		data(text);
		return this;
	}

	public TableRow data(final String name) {
		contents().add(new TableData(name));
		return this;
	}
	public TableRow data(final String... strings) {
		for (String s:strings) { data(s); }
		return this;
	}
	public TableRow data(final int name) {
		contents().add(new TableData(Integer.toString(name)));
		return this;
	}
	public TableRow data(final double name) {
		contents().add(new TableData(Double.toString(name)));
		return this;
	}
	public TableRow data(final long name) {
		contents().add(new TableData(Long.toString(name)));
		return this;
	}
}
