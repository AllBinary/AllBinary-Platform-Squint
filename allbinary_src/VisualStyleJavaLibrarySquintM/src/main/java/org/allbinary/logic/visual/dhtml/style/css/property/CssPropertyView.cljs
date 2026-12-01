;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package org.allbinary.logic.visual.dhtml.style.css.property

(ns CssPropertyView (:require-macros [JR]))

(JR/register 'CssPropertyView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :cssProperty nil)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1_oLjava_lang_String_ [this p_name]
  (let [ l_name (volatile! p_name)]
    nil (jinitfields this)
        (JR/fset this :cssProperty (CssProperty/jnew_1 @l_name)))
  this)

(declare jinit_1_oLjava_lang_String_ jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLorg_allbinary_logic_visual_dhtml_style_css_property_CssProperty_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljava/lang/String;" jinit_1_oLjava_lang_String_]["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Lorg/allbinary/logic/visual/dhtml/style/css/property/CssProperty;" jinit_1_oLorg_allbinary_logic_visual_dhtml_style_css_property_CssProperty_]] (rest jargs) jargs))

(defn jnew_1 [p_name ]
  (let [o (JR/alloc 'CssPropertyView)] (jinit_1 o p_name) o))

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node)]
    nil (jinitfields this)
        (JR/fset this :cssProperty (CssProperty/jnew_1 @l_node)))
  this)

    
(defn jinit_1_oLorg_allbinary_logic_visual_dhtml_style_css_property_CssProperty_ [this p_cssProperty]
  (let [ l_cssProperty (volatile! p_cssProperty)]
    nil (jinitfields this)
        (JR/fset this :cssProperty @l_cssProperty))
  this)

    
(defn jm_getProperty_0 [this]
  (let []
        (JR/fget this :cssProperty)))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        (JR/invoke (JR/fget this :cssProperty) :jm_toXmlNode_1 @l_document)))
(JR/signature 'CssPropertyView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



