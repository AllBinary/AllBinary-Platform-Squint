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
;; package org.allbinary.logic.visual.dhtml.style.css

(ns CssElementView (:require-macros [JR]))

(JR/register 'CssElementView nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :TITLE nil)
  (JR/fdefault this :DESCRIPTION nil)
  (JR/fdefault this :value nil)
  (JR/fdefault this :title nil)
  (JR/fdefault this :description nil)
  (JR/fdefault this :cssElementVector nil)
  (JR/fdefault this :cssPropertyVector nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :TITLE "title")
    (JR/fset this :DESCRIPTION "description")
  this)

    
(defn jinit_0 [this]
  (let [ l_stringUtil (volatile! nil)]
    nil (jinitfields this)
        (JR/fset this :cssPropertyVector (BasicArrayListD/jnew_0))
        (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
        (JR/fset this :title (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/fset this :description (JR/fget @l_stringUtil :EMPTY_STRING))
        (JR/fset this :value (JR/fget @l_stringUtil :EMPTY_STRING)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'CssElementView)] (jinit_0 o) o))

    
(defn jinit_1 [this p_node]
  (let [ l_node (volatile! p_node) l_valueNode (volatile! nil) l_titleValueNode (volatile! nil) l_stringUtil (volatile! nil) l_descriptionValueNode (volatile! nil) l_cssElementStyleNodeVector (volatile! nil) l_nodeList (volatile! nil) l_e (volatile! nil)]
    nil (jinitfields this)
        (try (do
            (vreset! l_valueNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'DomData "VALUE") (JR/invoke @l_node :jm_getChildNodes_0)))
            (JR/fset this :value (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_valueNode))
            (vreset! l_titleValueNode (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 (JR/fget this :TITLE) (JR/invoke @l_node :jm_getChildNodes_0)))
            (if (some? @l_titleValueNode)
                (do
                (JR/fset this :title (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_titleValueNode)))
                (do
                (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
                (JR/fset this :title (JR/fget @l_stringUtil :EMPTY_STRING))))
            (vreset! l_descriptionValueNode (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 (JR/fget this :DESCRIPTION) (JR/invoke @l_node :jm_getChildNodes_0)))
            (if (some? @l_descriptionValueNode)
                (do
                (JR/fset this :description (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_descriptionValueNode)))
                (do
                (JR/fset this :description (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Value: ") :jm_append_1 (JR/fget this :value)) :jm_append_1 "\nTitle: ") :jm_append_1 (JR/fget this :title)) :jm_append_1 "\nDescription: ") :jm_append_1 (JR/fget this :description))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
            (vreset! l_cssElementStyleNodeVector (JR/scall 'DomSearchHelper :jm_getAllNodes_2 (JR/fget (JR/scall 'CssElementData :jm_getInstance_0) :NAME) (JR/invoke @l_node :jm_getChildNodes_0)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Child Css Elements: ") (JR/s (JR/invoke @l_cssElementStyleNodeVector :jm_size_0))) this "CssElementView()")))
            (JR/fset this :cssElementVector (JR/scall 'CssElementsValidationFactory :jm_getInstance_1 @l_cssElementStyleNodeVector))
            (vreset! l_nodeList (JR/invoke @l_node :jm_getChildNodes_0))
            (JR/fset this :cssPropertyVector (JR/scall 'CssPropertiesValidationFactory :jm_getInstance_1 @l_nodeList)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Value: ") :jm_append_1 (JR/fget this :value)) :jm_append_1 "\nTitle: ") :jm_append_1 (JR/fget this :title)) :jm_append_1 "\nDescription: ") :jm_append_1 (JR/fget this :description))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR) @l_e)))
            (JR/jthrow (JR/jvm-new java.lang.Exception "CssElementView"))) :else (throw jt))))))
  this)

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'CssElementView)] (jinit_1 o p_node) o))

    
(defn jm_getValue_0 [this]
  (let []
        (JR/fget this :value)))

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'DomData "VALUE") (JR/fget this :value))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget this :TITLE) (JR/fget this :title))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget this :DESCRIPTION) (JR/fget this :description))
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil) l_node (volatile! nil) l_size (volatile! nil) l_cssPropertyDomNodeInterface (volatile! nil) l_index (volatile! nil) l_size2 (volatile! nil) l_cssElementDomNodeInterface (volatile! nil)]
        (vreset! l_hashMap (JR/invoke this :jm_toHashMap_0))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "CssView HashMap: ") (JR/s (JR/to-string-of @l_hashMap))) this "toXmlNode")))
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNodeWithValueNodes_3 @l_document (JR/fget (JR/scall 'CssElementData :jm_getInstance_0) :NAME) @l_hashMap))
        (vreset! l_size (JR/invoke (JR/fget this :cssPropertyVector) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_cssPropertyDomNodeInterface (JR/invoke (JR/fget this :cssPropertyVector) :jm_get_1 @l_index))
            (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_cssPropertyDomNodeInterface :jm_toXmlNode_1 @l_document))))
        (vreset! l_size2 (JR/invoke (JR/fget this :cssElementVector) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size2) (do (JR/vinc l_index 1 :int false))
            (vreset! l_cssElementDomNodeInterface (JR/invoke (JR/fget this :cssElementVector) :jm_get_1 @l_index))
            (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_cssElementDomNodeInterface :jm_toXmlNode_1 @l_document))))
        @l_node))
(JR/signature 'CssElementView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



