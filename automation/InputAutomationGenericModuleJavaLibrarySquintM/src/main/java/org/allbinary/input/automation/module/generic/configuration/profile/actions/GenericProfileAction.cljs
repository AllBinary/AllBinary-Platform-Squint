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
;; package org.allbinary.input.automation.module.generic.configuration.profile.actions

(ns GenericProfileAction (:require-macros [JR]))

(JR/register 'GenericProfileAction nil '[DomNodeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :genericProfileActionScript nil)
  (JR/fdefault this :genericProfileActionJPanel nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_genericProfileActionJPanel p_node]
  (let [ l_genericProfileActionJPanel (volatile! p_genericProfileActionJPanel) l_node (volatile! p_node) l_actionNameNode (volatile! nil)]
    nil (jinitfields this)
        (vreset! l_actionNameNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'GenericProfileActionData "NAME") (JR/invoke @l_node :jm_getChildNodes_0)))
        (if (some? @l_actionNameNode)
            (do
            (JR/fset this :name (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_actionNameNode)))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Profile Action Name Node Null"))))
        (JR/invoke this :jm_setGenericProfileActionScript_1 (GenericProfileActionScript/jnew_2 (JR/fget this :genericProfileActionJPanel) @l_node)))
  this)

(defn jnew_2 [p_genericProfileActionJPanel p_node ]
  (let [o (JR/alloc 'GenericProfileAction)] (jinit_2 o p_genericProfileActionJPanel p_node) o))

    
(defn jinit_1 [this p_name]
  (let [ l_name (volatile! p_name)]
    nil (jinitfields this)
        (JR/fset this :name @l_name)
        (JR/invoke this :jm_setGenericProfileActionScript_1 (GenericProfileActionScript/jnew_1 (JR/fget this :genericProfileActionJPanel))))
  this)

(defn jnew_1 [p_name ]
  (let [o (JR/alloc 'GenericProfileAction)] (jinit_1 o p_name) o))

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_setName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/fset this :name @l_name)))
(JR/signature 'GenericProfileAction :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'GenericProfileActionData "NAME") (JR/fget this :name))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "HashMap: ") (JR/s (JR/to-string-of @l_hashMap))) this "toHashMap()")
        @l_hashMap))

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil)]
        (vreset! l_node (JR/scall 'ModDomHelper :jm_createNodeWithValueNodes_3 @l_document (JR/sget 'GenericProfileActionData "NAME") (JR/invoke this :jm_toHashMap_0)))
        (JR/invoke @l_node :jm_appendChild_1 (JR/invoke (JR/invoke this :jm_getGenericProfileActionScript_0) :jm_toXmlNode_1 @l_document))
        @l_node))
(JR/signature 'GenericProfileAction :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)

    
(defn jm_getGenericProfileActionScript_0 [this]
  (let []
        (JR/fget this :genericProfileActionScript)))

    
(defn jm_setGenericProfileActionScript_1 [this p_genericProfileActionScript]
  (let [ l_genericProfileActionScript (volatile! p_genericProfileActionScript)]
        (JR/fset this :genericProfileActionScript @l_genericProfileActionScript)))
(JR/signature 'GenericProfileAction :jm_setGenericProfileActionScript_1 "Lorg/allbinary/input/automation/module/generic/configuration/profile/actions/script/GenericProfileActionScript;" 'jm_setGenericProfileActionScript_1)



