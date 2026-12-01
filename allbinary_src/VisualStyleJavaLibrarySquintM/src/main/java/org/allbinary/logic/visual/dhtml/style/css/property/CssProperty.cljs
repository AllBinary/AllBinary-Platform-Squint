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

(ns CssProperty (:require-macros [JR]))

(JR/register 'CssProperty nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :propertyName nil)
  (JR/fdefault this :cssPropertyValues nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1_oLjava_lang_String_ [this p_name]
  (let [ l_name (volatile! p_name)]
    nil (jinitfields this)
        (JR/fset this :propertyName @l_name)
        (JR/fset this :cssPropertyValues (CssPropertyValues/jnew_0)))
  this)

(declare jinit_1_oLjava_lang_String_ jinit_1_oLorg_w3c_dom_Node_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Ljava/lang/String;" jinit_1_oLjava_lang_String_]["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]] (rest jargs) jargs))

(defn jnew_1 [p_name ]
  (let [o (JR/alloc 'CssProperty)] (jinit_1 o p_name) o))

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node) l_propertyNode (volatile! nil) l_propertyValuesNode (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_propertyNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'DomData "VALUE") (JR/invoke @l_node :jm_getChildNodes_0)))
        (JR/fset this :propertyName (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_propertyNode))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :STYLE))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Name: ") (JR/s (JR/invoke this :jm_getName_0))) this "CssProperty()")))
        (vreset! l_propertyValuesNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'CssPropertyData :jm_getInstance_0) :VALUES) (JR/invoke @l_node :jm_getChildNodes_0)))
        (JR/fset this :cssPropertyValues (CssPropertyValues/jnew_1 @l_propertyValuesNode)))
  this)

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :propertyName)))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'CssPropertyData :jm_getInstance_0) :NAME) (JR/fget this :propertyName))
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil) l_node (volatile! nil)]
        (vreset! l_hashMap (JR/invoke this :jm_toHashMap_0))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "CssView HashMap: ") (JR/s (JR/to-string-of @l_hashMap))) this "toXmlNode()")))
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget (JR/scall 'CssPropertyData :jm_getInstance_0) :NAME) (JR/fget this :propertyName)))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke (JR/fget this :cssPropertyValues) :jm_toXmlNode_1 @l_document))
        @l_node))
(JR/signature 'CssProperty :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



