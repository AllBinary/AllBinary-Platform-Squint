;; 
;; AllBinary Open License Version 1 
;; Copyright (c) 2022 AllBinary 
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
;; package org.allbinary.image.gui

(ns CreateIconImagesJPanel (:require-macros [JR]))

(JR/register 'CreateIconImagesJPanel 'javax.swing.JPanel '[ImageProcessorInputCompositeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :imageProcessorInput nil)
  (JR/fdefault this :aboveJButton nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_imageProcessorInput]
  (let [ l_imageProcessorInput (volatile! p_imageProcessorInput) l_numberStringArray (volatile! nil) l_index (volatile! nil) l_araster (volatile! nil)]
        (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke this :jm_initComponents_0)
        (JR/fset this :imageProcessorInput @l_imageProcessorInput)
        (vreset! l_numberStringArray (JR/anew "String" 1 101))
        (JR/aset* @l_numberStringArray 0 (JR/s (int (JR/unchecked-negate (JR/c2i 1)))))
        (do (vreset! l_index 1)
            (JR/jfor false false (< @l_index 100) (do (JR/vinc l_index 1 :int false))
            (JR/aset* @l_numberStringArray @l_index (JR/s @l_index))))
        (vreset! l_araster (JR/invoke (JR/aget* (JR/invoke (JR/fget this :imageProcessorInput) :jm_getBufferedImageArray_0) 0) :jm_getAlphaRaster_0))
        (if (nil? @l_araster)
            (do
            (JR/println* "there is no Alpha channel!!!!!!!!!"))
            (do
            (JR/println* "Alpha channel found !"))))
  this)

(defn jnew_1 [p_imageProcessorInput ]
  (let [o (JR/alloc 'CreateIconImagesJPanel)] (jinit_1 o p_imageProcessorInput) o))

    
(defn jm_process_0 [this]
  (let []
        (JR/invoke (let [] (JR/anon java.lang.Thread this {
            :jm_run_0 (fn [jthis] (let [ l_logUtil (volatile! nil) l_imageUtil (volatile! nil) l_stringMaker (volatile! nil) l_imageProcessorInput (volatile! nil) l_files (volatile! nil) l_iconWidthList (volatile! nil) l_iconHeightList (volatile! nil) l_ANDROID (volatile! nil) l_IOS (volatile! nil) l_size (volatile! nil) l_width (volatile! nil) l_height (volatile! nil) l_generatedBufferedImageArray (volatile! nil) l_imagePersistanceUtil (volatile! nil) l_filePath (volatile! nil) l_endIndex (volatile! nil) l_path (volatile! nil) l_newFilePath (volatile! nil) l_index (volatile! nil) l_index2 (volatile! nil) l_e (volatile! nil)]
                (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                (try (do
                    (vreset! l_imageUtil (JR/scall 'ImageUtil :jm_getInstance_0))
                    (vreset! l_stringMaker (StringMaker/jnew_0))
                    (vreset! l_imageProcessorInput (JR/invoke (JR/enclosing jthis 'CreateIconImagesJPanel) :jm_getImageProcessorInput_0))
                    (vreset! l_files (JR/invoke @l_imageProcessorInput :jm_getFiles_0))
                    (vreset! l_iconWidthList (BasicArrayListD/jnew_0))
                    (vreset! l_iconHeightList (BasicArrayListD/jnew_0))
                    (JR/invoke @l_iconWidthList :jm_add_1 864)
                    (JR/invoke @l_iconHeightList :jm_add_1 864)
                    (vreset! l_ANDROID "android-icon-")
                    (vreset! l_IOS "ios-icon-")
                    (vreset! l_size (JR/invoke @l_iconWidthList :jm_size_0))
                    (vreset! l_width 0)
                    (vreset! l_height 0)
                    (do (vreset! l_index2 0)
                        (JR/jfor false false (< @l_index2 @l_size) (do (JR/vinc l_index2 1 :int false))
                        (vreset! l_width (JR/invoke (JR/invoke @l_iconWidthList :jm_get_1 @l_index2) :jm_intValue_0))
                        (vreset! l_height (JR/invoke (JR/invoke @l_iconHeightList :jm_get_1 @l_index2) :jm_intValue_0))
                        (vreset! l_generatedBufferedImageArray (JR/invoke @l_imageUtil :jm_createBufferedImage3_4 (JR/invoke @l_imageProcessorInput :jm_getBufferedImageArray_0) @l_width @l_height true))
                        (vreset! l_imagePersistanceUtil (JR/scall 'ImagePersistanceUtil :jm_getInstance_0))
                        (do (vreset! l_index 0)
                            (JR/jfor false false (< @l_index (JR/alen @l_generatedBufferedImageArray)) (do (JR/vinc l_index 1 :int false))
                            (vreset! l_filePath (JR/invoke (JR/aget* @l_files @l_index) :jm_getAbsolutePath_0))
                            (vreset! l_endIndex (JR/invoke @l_filePath :jm_lastIndexOf_1 \\))
                            (vreset! l_path (JR/invoke @l_filePath :jm_substring_2 0 (int (JR/unchecked-add @l_endIndex 1))))
                            (JR/invoke @l_stringMaker :jm_delete_2 0 (JR/invoke @l_stringMaker :jm_length_0))
                            (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringMaker :jm_append_1 @l_path) :jm_append_1 @l_ANDROID) :jm_appendint_1 @l_width) :jm_append_1 (JR/fget (JR/scall 'CanvasStrings :jm_getInstance_0) :_PNG))
                            (vreset! l_newFilePath (JR/to-string-of @l_stringMaker))
                            (JR/invoke @l_imagePersistanceUtil :jm_saveWithBatik_2 (JR/scall 'AbFile :jm_createAbFile_1 @l_newFilePath) (JR/aget* @l_generatedBufferedImageArray @l_index))
                            (JR/invoke @l_stringMaker :jm_delete_2 0 (JR/invoke @l_stringMaker :jm_length_0))
                            (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_stringMaker :jm_append_1 @l_path) :jm_append_1 @l_IOS) :jm_appendint_1 @l_width) :jm_append_1 (JR/fget (JR/scall 'CanvasStrings :jm_getInstance_0) :_PNG))
                            (vreset! l_newFilePath (JR/to-string-of @l_stringMaker))
                            (JR/invoke @l_imagePersistanceUtil :jm_saveWithBatik_2 (JR/scall 'AbFile :jm_createAbFile_1 @l_newFilePath) (JR/aget* @l_generatedBufferedImageArray @l_index))))))
                    (JR/invoke (JR/invoke (JR/enclosing jthis 'CreateIconImagesJPanel) :jm_getParent_0) :jm_repaint_0))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/invoke @l_logUtil :jm_put_4 (JR/fget (JR/fget jthis :commonStrings) :EXCEPTION) jthis (JR/fget (JR/fget jthis :commonStrings) :RUN) @l_e)) :else (throw jt)))))))} [])) :jm_start_0)))

    
(defn jm_getImageProcessorInput_0 [this]
  (let []
        (JR/fget this :imageProcessorInput)))

    
(defn jm_setImageProcessorInput_1 [this p_imageProcessorInput]
  (let [ l_imageProcessorInput (volatile! p_imageProcessorInput)]
        (JR/fset this :imageProcessorInput @l_imageProcessorInput)))
(JR/signature 'CreateIconImagesJPanel :jm_setImageProcessorInput_1 "Lorg/allbinary/media/image/ImageProcessorInput;" 'jm_setImageProcessorInput_1)

    
(defn jm_initComponents_0 [this]
  (let [ l_layout (volatile! nil)]
        (JR/fset this :aboveJButton (JR/jvm-new javax.swing.JButton))
        (JR/invoke (JR/fget this :aboveJButton) :jm_setText_1 "Process")
        (JR/invoke (JR/fget this :aboveJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_aboveJButtonActionPerformed_1 @l_evt)))} [])))
        (vreset! l_layout (JR/jvm-new javax.swing.GroupLayout this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addComponent_1 (JR/fget this :aboveJButton)) :jm_addGap_3 0 335 java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 javax.swing.GroupLayout$Alignment/LEADING) :jm_addGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_addComponent_1 (JR/fget this :aboveJButton)) :jm_addContainerGap_2 286 java.lang.Short/MAX_VALUE)))))

    
(defn jm_aboveJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_process_0)))
(JR/signature 'CreateIconImagesJPanel :jm_aboveJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_aboveJButtonActionPerformed_1)



