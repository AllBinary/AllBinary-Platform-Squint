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
;; package org.allbinary.logic.visual.dhtml.style

(ns StylesValidationFactory (:require-macros [JR]))

(JR/register 'StylesValidationFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (StylesValidationFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (StylesValidationFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'StylesValidationFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [this p_document]
  (let [ l_document (volatile! p_document) l_commonStrings (volatile! nil) l_nodeList (volatile! nil) l_stylesNode (volatile! nil) l_styleNodeList (volatile! nil) l_styleNode (volatile! nil) l_cssElementStyleNodeList (volatile! nil) l_styleNodesIndex (volatile! nil) l_index (volatile! nil)](JR/method
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (vreset! l_nodeList (JR/invoke @l_document :jm_getElementsByTagName_1 (JR/fget (JR/scall 'StylesData :jm_getInstance_0) :NAME)))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Style Present: ") (JR/s (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_document))) this (JR/fget @l_commonStrings :GET_INSTANCE))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Styles Present: ") (JR/s (JR/invoke @l_nodeList :jm_getLength_0))) this (JR/fget @l_commonStrings :GET_INSTANCE))))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_stylesNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (vreset! l_styleNodeList (JR/scall 'DomSearchHelper :jm_getAllNodes_2 (JR/fget (JR/scall 'StyleData :jm_getInstance_0) :NAME) (JR/invoke @l_stylesNode :jm_getChildNodes_0)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Number Of Style Nodes Present: ") (JR/s (JR/invoke @l_styleNodeList :jm_size_0))) this (JR/fget @l_commonStrings :GET_INSTANCE))))
            (do (vreset! l_styleNodesIndex 0)
                (JR/jfor false false (< @l_styleNodesIndex (JR/invoke @l_styleNodeList :jm_size_0)) (do (JR/vinc l_styleNodesIndex 1 :int false))
                (vreset! l_styleNode (JR/invoke @l_styleNodeList :jm_get_1 @l_styleNodesIndex))
                (vreset! l_cssElementStyleNodeList (JR/scall 'DomSearchHelper :jm_getAllNodes_2 (JR/fget (JR/scall 'CssElementData :jm_getInstance_0) :NAME) (JR/invoke @l_styleNode :jm_getChildNodes_0)))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Number Of Element Nodes Present: ") (JR/s (JR/invoke @l_cssElementStyleNodeList :jm_size_0))) this (JR/fget @l_commonStrings :GET_INSTANCE))))
                (JR/jreturn (JR/scall 'CssElementsValidationFactory :jm_getInstance_1 @l_cssElementStyleNodeList))))))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "No Style Present" this (JR/fget @l_commonStrings :GET_INSTANCE))))
        (BasicArrayListD/jnew_0))))
(JR/signature 'StylesValidationFactory :jm_getInstance_1 "Lorg/w3c/dom/Document;" 'jm_getInstance_1)

    
(defn jm_getInstance_1 [p_hashMap]
  (let [this nil l_hashMap (volatile! p_hashMap) l_stylesDocument (volatile! nil)]
        (vreset! l_stylesDocument (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'NameSpaceRequestParamData "DOCUMENT")))
        (JR/invoke (StylesValidationFactory/jm_getInstance_0) :jm_getInstance_1 @l_stylesDocument)))



