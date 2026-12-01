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
;; package org.allbinary.input.automation.module.configuration

(ns InputAutomationModuleConfiguration (:require-macros [JR]))

(JR/register 'InputAutomationModuleConfiguration nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :className nil)
  (JR/fdefault this :name nil)
  (JR/fdefault this :inputAutomationModuleInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InputAutomationModuleConfiguration)] (jinit_0 o) o))

    
(defn jinit_2 [this p_abeClientInformation p_node]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_node (volatile! p_node)]
    nil (jinitfields this)
        (JR/invoke this :jm_init_2 @l_abeClientInformation @l_node))
  this)

(defn jnew_2 [p_abeClientInformation p_node ]
  (let [o (JR/alloc 'InputAutomationModuleConfiguration)] (jinit_2 o p_abeClientInformation p_node) o))

    
(defn jinit_3 [this p_abeClientInformation p_name p_className]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_name (volatile! p_name) l_className (volatile! p_className)]
    nil (jinitfields this)
        (JR/invoke this :jm_setName_1 @l_name)
        (JR/invoke this :jm_setClassName_1 @l_className)
        (JR/invoke this :jm_init_1 @l_abeClientInformation))
  this)

(defn jnew_3 [p_abeClientInformation p_name p_className ]
  (let [o (JR/alloc 'InputAutomationModuleConfiguration)] (jinit_3 o p_abeClientInformation p_name p_className) o))

    
(defn jinit_1 [this p_inputAutomationModuleInterface]
  (let [ l_inputAutomationModuleInterface (volatile! p_inputAutomationModuleInterface)]
    nil (jinitfields this)
        (JR/invoke this :jm_setInputAutomationModuleInterface_1 @l_inputAutomationModuleInterface)
        (JR/invoke this :jm_setClassName_1 (JR/class-name (JR/fget this :inputAutomationModuleInterface))))
  this)

(defn jnew_1 [p_inputAutomationModuleInterface ]
  (let [o (JR/alloc 'InputAutomationModuleConfiguration)] (jinit_1 o p_inputAutomationModuleInterface) o))

    
(defn jm_init_2 [this p_abeClientInformation p_node]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_node (volatile! p_node) l_nodeList (volatile! nil) l_classNameNode (volatile! nil)]
        (vreset! l_nodeList (JR/invoke @l_node :jm_getChildNodes_0))
        (if (some? @l_nodeList)
            (do
            (vreset! l_classNameNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'DynamicObjectData "NAME") @l_nodeList))
            (if (some? @l_classNameNode)
                (do
                (JR/invoke this :jm_setClassName_1 (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_classNameNode))
                (JR/invoke this :jm_init_1 @l_abeClientInformation))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Class Node Null" this (JR/fget (JR/fget this :commonStrings) :INIT)))))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (JR/sget 'InputAutomationData "NAME")) (JR/s " Node Has No Children")) this "Contructor")))))
(JR/signature 'InputAutomationModuleConfiguration :jm_init_2 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Lorg/w3c/dom/Node;" 'jm_init_2)

    
(defn jm_init_1 [this p_abeClientInformation]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Name: ") (JR/s (JR/invoke this :jm_getName_0))) this (JR/fget (JR/fget this :commonStrings) :INIT))
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "ClassName: ") (JR/s (JR/fget this :className))) this (JR/fget (JR/fget this :commonStrings) :INIT))
            (JR/invoke this :jm_setInputAutomationModuleInterface_1 (JR/invoke (JR/invoke (JR/scall 'AbeFactory :jm_getInstance_0) :jm_getInstance_0) :jm_getInstance_2 @l_abeClientInformation (JR/invoke this :jm_getClassName_0))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :INIT) @l_e)
            (JR/jthrow (JR/jvm-new java.lang.RuntimeException))) :else (throw jt)))))))
(JR/signature 'InputAutomationModuleConfiguration :jm_init_1 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;" 'jm_init_1)

    
(defn jm_toDomNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_classNameNode (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'InputAutomationModuleData "NAME")))
        (vreset! l_classNameNode (JR/scall 'ModDomHelper :jm_createTextNode_3 @l_document (JR/sget 'DynamicObjectData "NAME") (JR/invoke this :jm_getClassName_0)))
        (JR/invoke @l_node :jm_appendChild_1 @l_classNameNode)
        @l_node))
(JR/signature 'InputAutomationModuleConfiguration :jm_toDomNode_1 "Lorg/w3c/dom/Document;" 'jm_toDomNode_1)

    
(defn jm_getName_0 [this]
  (let []
        (JR/fget this :name)))

    
(defn jm_setName_1 [this p_name]
  (let [ l_name (volatile! p_name)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Name: ") (JR/s @l_name)) this "setName")
        (JR/fset this :name @l_name)))
(JR/signature 'InputAutomationModuleConfiguration :jm_setName_1 "Ljava/lang/String;" 'jm_setName_1)

    
(defn jm_getClassName_0 [this]
  (let []
        (JR/fget this :className)))

    
(defn jm_setClassName_1 [this p_className]
  (let [ l_className (volatile! p_className)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "ClassName : ") (JR/s @l_className)) this "setClassName")
        (JR/fset this :className @l_className)))
(JR/signature 'InputAutomationModuleConfiguration :jm_setClassName_1 "Ljava/lang/String;" 'jm_setClassName_1)

    
(defn jm_getInputAutomationModuleInterface_0 [this]
  (let []
        (JR/fget this :inputAutomationModuleInterface)))

    
(defn jm_setInputAutomationModuleInterface_1 [this p_inputAutomationModuleInterface]
  (let [ l_inputAutomationModuleInterface (volatile! p_inputAutomationModuleInterface)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "InputAutomationModuleFactoryInterface : ") (JR/s @l_inputAutomationModuleInterface)) this "setInputAutomationModuleInterface")
        (JR/fset this :inputAutomationModuleInterface @l_inputAutomationModuleInterface)
        (JR/invoke this :jm_setName_1 (JR/invoke (JR/fget this :inputAutomationModuleInterface) :jm_getName_0))))
(JR/signature 'InputAutomationModuleConfiguration :jm_setInputAutomationModuleInterface_1 "Lorg/allbinary/input/automation/module/InputAutomationModuleFactoryInterface;" 'jm_setInputAutomationModuleInterface_1)



