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
;; package org.allbinary.input.automation.module.generic.configuration.profile

(ns GenericProfile (:require-macros [JR]))

(JR/register 'GenericProfile nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :vector nil)
  (JR/fdefault this :genericProfileActions nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1_oLorg_w3c_dom_Node_ [this p_node]
  (let [ l_node (volatile! p_node) l_nodeList (volatile! nil) l_profileNode (volatile! nil) l_genericProfileDataWorkerType (volatile! nil) l_index (volatile! nil)]
    nil (jinitfields this)
        (JR/invoke this :jm_setName_1 (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_node))
        (JR/fset this :vector (BasicArrayListD/jnew_0))
        (vreset! l_nodeList (JR/invoke @l_node :jm_getChildNodes_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "Name: ") (JR/s (JR/invoke this :jm_getName_0)))) (JR/s " Child Nodes: "))) (JR/s (JR/invoke @l_nodeList :jm_getLength_0))) this "Contructor")
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
            (vreset! l_profileNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
            (if (== (JR/invoke (JR/invoke @l_profileNode :jm_getNodeName_0) :jm_compareTo_1 (JR/sget 'GenericProfileDataWorkerData "NAME")) 0)
                (do
                (vreset! l_genericProfileDataWorkerType (JR/scall 'GenericProfileDataWorkerType :jm_getInstance_1 @l_profileNode))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Adding GenericProfileDataWorkerType: ") (JR/s (JR/to-string-of @l_genericProfileDataWorkerType))) this "Contructor")
                (JR/invoke (JR/fget this :vector) :jm_add_1 @l_genericProfileDataWorkerType))))))
  this)

(declare jinit_1_oLorg_w3c_dom_Node_ jinit_1_oLjava_lang_String_)
(defn jinit_1 [& jargs]
  (JR/overload "jinit_1" [["Lorg/w3c/dom/Node;" jinit_1_oLorg_w3c_dom_Node_]["Ljava/lang/String;" jinit_1_oLjava_lang_String_]] (rest jargs) jargs))

(defn jnew_1 [p_node ]
  (let [o (JR/alloc 'GenericProfile)] (jinit_1 o p_node) o))

    
(defn jinit_1_oLjava_lang_String_ [this p_name]
  (let [ l_name (volatile! p_name)]
    nil (jinitfields this)
        (JR/invoke this :jm_setName_1 @l_name)
        (JR/fset this :vector (BasicArrayListD/jnew_0)))
  this)

    
(defn jm_getGenericProfileDataWorkerTypeVector_0 [this]
  (let []
        (JR/fget this :vector)))

    
(defn jm_add_1 [this p_genericProfileDataWorkerType]
  (let [ l_genericProfileDataWorkerType (volatile! p_genericProfileDataWorkerType)]
        (if (not (JR/invoke (JR/fget this :vector) :jm_contains_1 @l_genericProfileDataWorkerType))
            (do
            (JR/invoke (JR/fget this :vector) :jm_add_1 @l_genericProfileDataWorkerType)))))
(JR/signature 'GenericProfile :jm_add_1 "Lorg/allbinary/input/automation/module/generic/configuration/profile/GenericProfileDataWorkerType;" 'jm_add_1)

    
(defn jm_remove_1 [this p_genericProfileDataWorkerType]
  (let [ l_genericProfileDataWorkerType (volatile! p_genericProfileDataWorkerType)]
        (JR/invoke (JR/fget this :vector) :jm_remove_1 @l_genericProfileDataWorkerType)))
(JR/signature 'GenericProfile :jm_remove_1 "Lorg/allbinary/input/automation/module/generic/configuration/profile/GenericProfileDataWorkerType;" 'jm_remove_1)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_size (volatile! nil) l_genericProfileDataWorkerType (volatile! nil) l_index (volatile! nil)]
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createTextNode_3 @l_document (JR/sget 'GenericProfileData "NAME") (JR/fget this :name)))
        (vreset! l_size (JR/invoke (JR/fget this :vector) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_genericProfileDataWorkerType (JR/invoke (JR/fget this :vector) :jm_get_1 @l_index))
            (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_genericProfileDataWorkerType :jm_toXmlNode_1 @l_document))))
        @l_node))
(JR/signature 'GenericProfile :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_setName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/fset this :name @l_name)))
(JR/signature 'GenericProfile :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_getGenericProfileActions_0 [this]
  (let []
        (JR/fget this :genericProfileActions)))

    
(defn jm_setGenericProfileActions_1 [this p_genericProfileActions]
  (let [ l_genericProfileActions (volatile! p_genericProfileActions)]
        (JR/fset this :genericProfileActions @l_genericProfileActions)))
(JR/signature 'GenericProfile :jm_setGenericProfileActions_1 "Lorg/allbinary/input/automation/module/generic/configuration/profile/actions/GenericProfileActions;" 'jm_setGenericProfileActions_1)



