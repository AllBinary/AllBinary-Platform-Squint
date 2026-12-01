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

(ns CssPropertyValues (:require-macros [JR]))

(JR/register 'CssPropertyValues nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :propertyValueVector nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :propertyValueVector (BasicArrayListD/jnew_0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'CssPropertyValues)] (jinit_0 o) o))

    
(defn jinit_1 [this p_node]
  (let [ l_node (volatile! p_node) l_indexPropertyValueHashMap (volatile! nil) l_cssPropertyNodeVector (volatile! nil) l_size (volatile! nil) l_cssPropertyValueNode (volatile! nil) l_valueNode (volatile! nil) l_propertyValue (volatile! nil) l_indexNode (volatile! nil) l_indexValue (volatile! nil) l_index (volatile! nil) l_size2 (volatile! nil) l_indexInt (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_indexPropertyValueHashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/fset this :propertyValueVector (BasicArrayListD/jnew_0))
        (vreset! l_cssPropertyNodeVector (JR/scall 'DomSearchHelper :jm_getAllNodes_2 (JR/fget (JR/scall 'CssPropertyValueData :jm_getInstance_0) :NAME) (JR/invoke @l_node :jm_getChildNodes_0)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :STYLE))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Number Of Properties: ") (JR/s (JR/invoke @l_cssPropertyNodeVector :jm_size_0))) this "CssProperties()")))
        (vreset! l_size (JR/invoke @l_cssPropertyNodeVector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_cssPropertyValueNode (JR/invoke @l_cssPropertyNodeVector :jm_get_1 @l_index))
            (vreset! l_valueNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'DomData "VALUE") (JR/invoke @l_cssPropertyValueNode :jm_getChildNodes_0)))
            (vreset! l_propertyValue (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_valueNode))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :STYLE))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Property Value: ") (JR/s @l_propertyValue)) this "CssProperties()")))
            (vreset! l_indexNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'DomData "INDEX") (JR/invoke @l_cssPropertyValueNode :jm_getChildNodes_0)))
            (vreset! l_indexValue (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_indexNode))
            (JR/invoke @l_indexPropertyValueHashMap :jm_put_2 @l_indexValue @l_propertyValue)))
        (vreset! l_size2 (JR/invoke (JR/invoke @l_indexPropertyValueHashMap :jm_keySet_0) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size2) (do (JR/vinc l_index 1 :int false))
            (vreset! l_indexInt (long @l_index))
            (vreset! l_propertyValue (JR/invoke @l_indexPropertyValueHashMap :jm_get_1 (JR/to-string-of @l_indexInt)))
            (JR/invoke (JR/fget this :propertyValueVector) :jm_add_1 @l_propertyValue))))
  this)

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'CssPropertyValues)] (jinit_1 o p_node) o))

    
(defn jm_toHashMap_0 [this]
  (let [ l_commonSeps (volatile! nil) l_cssPropertyValueData (volatile! nil) l_hashMap (volatile! nil) l_stringBuffer (volatile! nil) l_size (volatile! nil) l_value (volatile! nil) l_index (volatile! nil)]
        (vreset! l_commonSeps (JR/scall 'CommonSeps :jm_getInstance_0))
        (vreset! l_cssPropertyValueData (JR/scall 'CssPropertyValueData :jm_getInstance_0))
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (vreset! l_size (JR/invoke (JR/fget this :propertyValueVector) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_value (JR/invoke (JR/fget this :propertyValueVector) :jm_get_1 @l_index))
            (JR/invoke @l_stringBuffer :jm_delete_2 0 (JR/invoke @l_stringBuffer :jm_length_0))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_cssPropertyValueData :NAME))
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :BRACKET_OPEN))
            (JR/invoke @l_stringBuffer :jm_appendint_1 @l_index)
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget @l_commonSeps :BRACKET_CLOSE))
            (JR/invoke @l_hashMap :jm_put_2 (JR/to-string-of @l_stringBuffer) @l_value)
            (JR/vinc l_index 1 :int false)))
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil)]
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (vreset! l_hashMap (JR/invoke this :jm_toHashMap_0))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "CssPropertyValues HashMap: ") (JR/s (JR/to-string-of @l_hashMap))) this "toXmlNode()")))
        (JR/scall 'ModDomHelper :jm_createNameValueIndexNodes_4 @l_document (JR/fget (JR/scall 'CssPropertyData :jm_getInstance_0) :VALUES) (JR/fget (JR/scall 'CssPropertyValueData :jm_getInstance_0) :NAME) (JR/fget this :propertyValueVector))))
(JR/signature 'CssPropertyValues :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



