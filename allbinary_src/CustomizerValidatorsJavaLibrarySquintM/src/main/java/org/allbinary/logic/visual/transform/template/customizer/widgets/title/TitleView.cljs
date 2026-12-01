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
;; package org.allbinary.logic.visual.transform.template.customizer.widgets.title

(ns TitleView (:require-macros [JR]))

(JR/register 'TitleView nil '[DomNodeInterface])

(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "None")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :title nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :title (TitleView/jstatic_NAME)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'TitleView)] (jinit_0 o) o))

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node) l_titleTextNode (volatile! nil) l_valueNode (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_titleTextNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'TitleData :jm_getInstance_0) :TEXT) (JR/invoke @l_node :jm_getChildNodes_0)))
        (vreset! l_valueNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'DomData "VALUE") (JR/invoke @l_titleTextNode :jm_getChildNodes_0)))
        (JR/fset this :title (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_valueNode))
        (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :title))
            (do
            (JR/fset this :title (TitleView/jstatic_NAME))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Title: ") (JR/s (JR/invoke this :jm_getTitle_0))) this "Consructor()"))))
  this)

(declare jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLjava_util_HashMap_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Ljava/util/HashMap;" jinit_1_oLjava_util_HashMap_]] (rest jargs) jargs))

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'TitleView)] (jinit_1 o p_node) o))

    
(defn jinit_1_oLjava_util_HashMap_ [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    nil (jinitfields this)
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "HashMap: ") (JR/s (JR/to-string-of @l_hashMap))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))))
        (JR/invoke this :jm_getFormData_1 @l_hashMap))
  this)

    
(defn jm_getTitle_0 [this]
  (let []
        (JR/fget this :title)))

    
(defn jm_getFormData_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
        (JR/fset this :title (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'TitleData :jm_getInstance_0) :TEXT)))
        (if (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 (JR/fget this :title))
            (do
            (JR/fset this :title (TitleView/jstatic_NAME))))))
(JR/signature 'TitleView :jm_getFormData_1 "Ljava/util/HashMap;" 'jm_getFormData_1)

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/scall 'TitleData :jm_getInstance_0) :TEXT) (JR/invoke this :jm_getTitle_0))
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke this :jm_toHashMap_0))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "TitleView HashMap: ") (JR/s (JR/to-string-of @l_hashMap))) this "toXmlNode()")))
        (JR/scall 'ModDomHelper :jm_createNameValueNodes_3 @l_document (JR/fget (JR/scall 'TitleData :jm_getInstance_0) :NAME) @l_hashMap)))
(JR/signature 'TitleView :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



