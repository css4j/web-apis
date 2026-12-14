/*
 * Copyright (c) 2010 World Wide Web Consortium,
 *
 * (Massachusetts Institute of Technology, European Research Consortium for
 * Informatics and Mathematics, Keio University). All Rights Reserved. This
 * work is distributed under the W3C(r) Software License [1] in the hope that
 * it will be useful, but WITHOUT ANY WARRANTY; without even the implied
 * warranty of MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.
 *
 * [1] http://www.w3.org/Consortium/Legal/2002/copyright-software-20021231
 */

package org.w3c.dom.svg;

import org.w3c.dom.DOMException;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.w3c.dom.css.DocumentCSS;
import org.w3c.dom.css.ViewCSS;
import org.w3c.dom.events.DocumentEvent;
import org.w3c.dom.events.EventTarget;

public interface SVGSVGElement extends SVGElement, SVGTests, SVGLangSpace, SVGExternalResourcesRequired, SVGStylable,
		SVGLocatable, SVGFitToViewBox, SVGZoomAndPan, EventTarget, DocumentEvent, ViewCSS, DocumentCSS {
	SVGAnimatedLength getX();

	SVGAnimatedLength getY();

	SVGAnimatedLength getWidth();

	SVGAnimatedLength getHeight();

	String getContentScriptType();

	void setContentScriptType(String contentScriptType) throws DOMException;

	String getContentStyleType();

	void setContentStyleType(String contentStyleType) throws DOMException;

	/**
	 * The position and size of the viewport (implicit or explicit) that corresponds
	 * to this {@code svg} element.
	 * 
	 * <p>
	 * When the user agent is actually rendering the content, then the position and
	 * size values represent the actual values when rendering. The position and size
	 * values are unitless values in the coordinate system of the parent element. If
	 * no parent element exists (i.e., {@code svg} element represents the root of
	 * the document tree), if this SVG document is embedded as part of another
	 * document (e.g., via the HTML {@code object} element), then the position and
	 * size are unitless values in the coordinate system of the parent document. (If
	 * the parent uses CSS or XSL layout, then unitless values represent pixel units
	 * for the current CSS or XSL viewport, as described in the CSS2 specification.)
	 * If the parent element does not have a coordinate system, then the user agent
	 * should provide reasonable default values for this attribute.
	 * </p>
	 * 
	 * @return the position and size of the viewport.
	 */
	SVGRect getViewport();

	@Deprecated
	default float getPixelUnitToMillimeterX() {
		return 0.2645833333333333333333333333f;
	}

	@Deprecated
	default float getPixelUnitToMillimeterY() {
		return 0.2645833333333333333333333333f;
	}

	@Deprecated
	default float getScreenPixelToMillimeterX() {
		return 0.2645833333333333333333333333f;
	}

	@Deprecated
	default float getScreenPixelToMillimeterY() {
		return 0.2645833333333333333333333333f;
	}

	boolean getUseCurrentView();

	void setUseCurrentView(boolean useCurrentView) throws DOMException;

	SVGViewSpec getCurrentView();

	float getCurrentScale();

	void setCurrentScale(float currentScale) throws DOMException;

	SVGPoint getCurrentTranslate();

	int suspendRedraw(int max_wait_milliseconds);

	void unsuspendRedraw(int suspend_handle_id) throws DOMException;

	void unsuspendRedrawAll();

	void forceRedraw();

	void pauseAnimations();

	void unpauseAnimations();

	boolean animationsPaused();

	float getCurrentTime();

	void setCurrentTime(float seconds);

	/**
	 * Get the descendants of this element that intersect with the given rectangle
	 * using {@code referenceElement} as the element in whose coordinate space
	 * {@code rect} is to be interpreted.
	 * 
	 * @param rect             the rectangle.
	 * @param referenceElement If not null, then any intersected element that
	 *                         doesn't have the referenceElement as ancestor must
	 *                         not be included in the returned NodeList.
	 * @return the list of matching descendants.
	 */
	NodeList getIntersectionList(SVGRect rect, SVGElement referenceElement);

	/**
	 * Get the descendants of this element element that are enclosed within the
	 * given rectangle, using {@code referenceElement} as the element in whose
	 * coordinate space {@code rect} is to be interpreted.
	 * 
	 * @param rect             the rectangle.
	 * @param referenceElement If not null, then any enclosed element that doesn't
	 *                         have the referenceElement as ancestor must not be
	 *                         included in the returned NodeList.
	 * @return the list of matching descendants.
	 */
	NodeList getEnclosureList(SVGRect rect, SVGElement referenceElement);

	boolean checkIntersection(SVGElement element, SVGRect rect);

	boolean checkEnclosure(SVGElement element, SVGRect rect);

	void deselectAll();

	SVGNumber createSVGNumber();

	SVGLength createSVGLength();

	SVGAngle createSVGAngle();

	SVGPoint createSVGPoint();

	SVGMatrix createSVGMatrix();

	SVGRect createSVGRect();

	SVGTransform createSVGTransform();

	SVGTransform createSVGTransformFromMatrix(SVGMatrix matrix);

	Element getElementById(String elementId);
}
