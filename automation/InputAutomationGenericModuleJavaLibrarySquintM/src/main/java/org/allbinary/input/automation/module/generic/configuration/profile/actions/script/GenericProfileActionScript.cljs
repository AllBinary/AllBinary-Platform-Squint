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
;; package org.allbinary.input.automation.module.generic.configuration.profile.actions.script

(ns GenericProfileActionScript (:require-macros [JR]))

(JR/register 'GenericProfileActionScript 'javax.swing.tree.DefaultMutableTreeNode '[ProfileActionScriptNodeInterface])

(def jsv_NAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_NAME [] (JR/ensure-init jclinit-state jclinit) @jsv_NAME)
(defn jstatic_set_NAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_NAME "Root")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :genericProfileActionJPanel nil)
  (JR/fdefault this :profileActionConditionInterfaceVector nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_genericProfileActionJPanel p_node]
  (let [ l_genericProfileActionJPanel (volatile! p_genericProfileActionJPanel) l_node (volatile! p_node) l_actionScriptNode (volatile! nil) l_nodeList (volatile! nil) l_actionConditionNode (volatile! nil) l_index (volatile! nil)]
        (JR/jsuper-init this 'javax.swing.tree.DefaultMutableTreeNode [(GenericProfileActionScript/jstatic_NAME)]) (jinitfields this)
        (JR/fset this :genericProfileActionJPanel @l_genericProfileActionJPanel)
        (JR/invoke this :jm_setProfileActionConditionInterfaceVector_1 (BasicArrayListD/jnew_0))
        (vreset! l_actionScriptNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/sget 'GenericProfileActionData "SCRIPT") (JR/invoke @l_node :jm_getChildNodes_0)))
        (if (some? @l_actionScriptNode)
            (do
            (vreset! l_nodeList (JR/invoke @l_actionScriptNode :jm_getChildNodes_0))
            (do (vreset! l_index 0)
                (JR/jfor false false (< @l_index (JR/invoke @l_nodeList :jm_getLength_0)) (do (JR/vinc l_index 1 :int false))
                (vreset! l_actionConditionNode (JR/invoke @l_nodeList :jm_item_1 @l_index))
                (if (JR/eq (JR/invoke @l_actionConditionNode :jm_getNodeType_0) (JR/sget 'Node "ELEMENT_NODE"))
                    (do
                    (JR/invoke this :jm_addCondition_1 (JR/scall 'ProfileActionScriptConditionFactory :jm_getInstance_1 @l_actionConditionNode)))))))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Profile Action Script Node Null")))))
  this)

(defn jnew_2 [p_genericProfileActionJPanel p_node ]
  (let [o (JR/alloc 'GenericProfileActionScript)] (jinit_2 o p_genericProfileActionJPanel p_node) o))

    
(defn jinit_1 [this p_genericProfileActionJPanel]
  (let [ l_genericProfileActionJPanel (volatile! p_genericProfileActionJPanel)]
    (JR/jsuper-init this 'javax.swing.tree.DefaultMutableTreeNode []) (jinitfields this)
        (JR/fset this :genericProfileActionJPanel @l_genericProfileActionJPanel)
        (JR/invoke this :jm_setProfileActionConditionInterfaceVector_1 (BasicArrayListD/jnew_0)))
  this)

(defn jnew_1 [p_genericProfileActionJPanel ]
  (let [o (JR/alloc 'GenericProfileActionScript)] (jinit_1 o p_genericProfileActionJPanel) o))

    
(defn jm_addCondition_1 [this p_profileActionScriptNodeInterface]
  (let [ l_profileActionScriptNodeInterface (volatile! p_profileActionScriptNodeInterface)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "addCondition")
        (JR/invoke (JR/invoke this :jm_getProfileActionConditionInterfaceVector_0) :jm_add_1 @l_profileActionScriptNodeInterface)
        (JR/invoke this :jm_add_1 @l_profileActionScriptNodeInterface)))
(JR/signature 'GenericProfileActionScript :jm_addCondition_1 "Lorg/allbinary/input/automation/actions/script/ProfileActionScriptNodeInterface;" 'jm_addCondition_1)

    
(defn jm_removeCondition_1 [this p_profileActionScriptNodeInterface]
  (let [ l_profileActionScriptNodeInterface (volatile! p_profileActionScriptNodeInterface)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "removeCondition")
        (JR/invoke (JR/invoke this :jm_getProfileActionConditionInterfaceVector_0) :jm_remove_1 @l_profileActionScriptNodeInterface)
        (JR/invoke this :jm_remove_1 @l_profileActionScriptNodeInterface)))
(JR/signature 'GenericProfileActionScript :jm_removeCondition_1 "Lorg/allbinary/input/automation/actions/script/ProfileActionScriptNodeInterface;" 'jm_removeCondition_1)

    
(defn jm_toHashMap_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (JR/scall 'StdUtil :jm_getInstance_0) :jm_createHashMap_0))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "HashMap: ") (JR/s (JR/to-string-of @l_hashMap))) this "toHashMap()")
        @l_hashMap))

    
(defn jm_getProfileActionConditionInterfaceVector_0 [this]
  (let []
        (JR/fget this :profileActionConditionInterfaceVector)))

    
(defn jm_setProfileActionConditionInterfaceVector_1 [this p_profileActionConditionInterfaceVector]
  (let [ l_profileActionConditionInterfaceVector (volatile! p_profileActionConditionInterfaceVector)]
        (JR/fset this :profileActionConditionInterfaceVector @l_profileActionConditionInterfaceVector)))
(JR/signature 'GenericProfileActionScript :jm_setProfileActionConditionInterfaceVector_1 "Lorg/allbinary/util/BasicArrayList;" 'jm_setProfileActionConditionInterfaceVector_1)

    
(defn jm_toXmlNode_1 [this p_document]
  (let [ l_document (volatile! p_document) l_node (volatile! nil) l_vector (volatile! nil) l_size (volatile! nil) l_profileActionConditionInterface (volatile! nil) l_index (volatile! nil)]
        (vreset! l_node (JR/invoke @l_document :jm_createElement_1 (JR/sget 'GenericProfileActionData "SCRIPT")))
        (vreset! l_vector (JR/invoke this :jm_getProfileActionConditionInterfaceVector_0))
        (vreset! l_size (JR/invoke @l_vector :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_profileActionConditionInterface (JR/invoke @l_vector :jm_get_1 @l_index))
            (JR/invoke @l_node :jm_appendChild_1 (JR/invoke @l_profileActionConditionInterface :jm_toXmlNode_1 @l_document))))
        @l_node))
(JR/signature 'GenericProfileActionScript :jm_toXmlNode_1 "Lorg/w3c/dom/Document;" 'jm_toXmlNode_1)



