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
;; package org.allbinary.image.gui

(ns MirrorSpriteImageJPanel (:require-macros [JR]))

(JR/register 'MirrorSpriteImageJPanel 'javax.swing.JPanel '[ImageProcessorInputCompositeInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :imageStrings nil)
  (JR/fdefault this :imageProcessorInput nil)
  (JR/fdefault this :result nil)
  (JR/fdefault this :generateJButton nil)
  (JR/fdefault this :horizontalJCheckBox nil)
  (JR/fdefault this :imageHeightIsFrameSizeJCheckBox nil)
  (JR/fdefault this :jLabel2 nil)
  (JR/fdefault this :jLayeredPane1 nil)
  (JR/fdefault this :jPanel1 nil)
  (JR/fdefault this :jPanel2 nil)
  (JR/fdefault this :jPanel3 nil)
  (JR/fdefault this :verticleJCheckBox nil)
  (JR/fdefault this :writeOverOriginalJCheckBox nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :imageStrings (JR/scall 'ImageStrings :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_imageProcessorInput]
  (let [ l_imageProcessorInput (volatile! p_imageProcessorInput)]
        (JR/jsuper-init this 'javax.swing.JPanel []) (jinitfields this)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Starting" this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR))
        (JR/invoke this :jm_initComponents_0)
        (JR/fset this :imageProcessorInput @l_imageProcessorInput))
  this)

(defn jnew_1 [p_imageProcessorInput ]
  (let [o (JR/alloc 'MirrorSpriteImageJPanel)] (jinit_1 o p_imageProcessorInput) o))

    
(defn jm_process_0 [this]
  (let []
        (JR/invoke (let [] (JR/anon java.lang.Thread this {
            :jm_run_0 (fn [jthis] (let [ l_logUtil (volatile! nil) l_generatedBufferedImageArray (volatile! nil) l_imageProcessorInput (volatile! nil) l_bufferedImageArray (volatile! nil) l_file (volatile! nil) l_filePath (volatile! nil) l_extensionIndex (volatile! nil) l_isWritten (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
                (vreset! l_logUtil (JR/scall 'LogUtil :jm_getInstance_0))
                (try (do
                    (vreset! l_generatedBufferedImageArray nil)
                    (vreset! l_imageProcessorInput (JR/invoke (JR/enclosing jthis 'MirrorSpriteImageJPanel) :jm_getImageProcessorInput_0))
                    (vreset! l_bufferedImageArray (JR/invoke @l_imageProcessorInput :jm_getBufferedImageArray_0))
                    (do (vreset! l_index 0)
                        (JR/jfor false false (< @l_index (JR/alen @l_bufferedImageArray)) (do (JR/vinc l_index 1 :int false))
                        (vreset! l_generatedBufferedImageArray (JR/invoke (JR/scall 'MirrorImageUtil :jm_getInstance_0) :jm_getImages_3 (JR/aget* @l_bufferedImageArray @l_index) (JR/invoke (JR/fget (JR/enclosing jthis 'MirrorSpriteImageJPanel) :verticleJCheckBox) :jm_isSelected_0) (JR/invoke (JR/fget (JR/enclosing jthis 'MirrorSpriteImageJPanel) :horizontalJCheckBox) :jm_isSelected_0)))
                        (JR/fset (JR/enclosing jthis 'MirrorSpriteImageJPanel) :result (JR/invoke (JR/scall 'BufferedImageUtil2 :jm_getInstance_0) :jm_createSpriteImage_1 @l_generatedBufferedImageArray))
                        (JR/invoke (JR/invoke (JR/enclosing jthis 'MirrorSpriteImageJPanel) :jm_getParent_0) :jm_repaint_0)
                        (vreset! l_file (JR/aget* (JR/invoke @l_imageProcessorInput :jm_getFiles_0) @l_index))
                        (if (not (JR/invoke (JR/fget (JR/enclosing jthis 'MirrorSpriteImageJPanel) :writeOverOriginalJCheckBox) :jm_isSelected_0))
                            (do
                            (vreset! l_filePath (JR/invoke @l_file :jm_getAbsolutePath_0))
                            (vreset! l_extensionIndex (JR/invoke @l_filePath :jm_indexOf_1 (JR/fget (JR/fget jthis :imageStrings) :PNG_EXTENSION)))
                            (vreset! l_filePath (str (JR/s (str (JR/s (JR/invoke @l_filePath :jm_substring_2 0 @l_extensionIndex)) (JR/s "_mirror"))) (JR/s (JR/fget (JR/fget jthis :imageStrings) :PNG_EXTENSION))))
                            (JR/invoke @l_logUtil :jm_putF_3 (str (JR/s "Renamed File: ") (JR/s @l_filePath)) jthis (JR/fget (JR/fget jthis :commonStrings) :RUN))
                            (vreset! l_file (JR/jvm-new java.io.File @l_filePath))))
                        (vreset! l_isWritten (javax.imageio.ImageIO/write (JR/fget (JR/enclosing jthis 'MirrorSpriteImageJPanel) :result) (JR/fget (JR/fget jthis :imageStrings) :PNG) @l_file))
                        (JR/invoke @l_logUtil :jm_putF_3 (str (JR/s (str (JR/s (str (JR/s "File: ") (JR/s @l_file))) (JR/s " Wrote: "))) (JR/s @l_isWritten)) jthis (JR/fget (JR/fget jthis :commonStrings) :RUN)))))
                    (catch :default jt (let [je (JR/caught jt)] (cond
                        (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                    (JR/invoke @l_logUtil :jm_put_4 (JR/fget (JR/fget jthis :commonStrings) :EXCEPTION) jthis (JR/fget (JR/fget jthis :commonStrings) :RUN) @l_e)) :else (throw jt)))))))} [])) :jm_start_0)))

    
(defn jm_initComponents_0 [this]
  (let [ l_jPanel1Layout (volatile! nil) l_jPanel2Layout (volatile! nil) l_jPanel3Layout (volatile! nil) l_layout (volatile! nil)]
        (JR/fset this :jLayeredPane1 (JR/jvm-new javax.swing.JLayeredPane))
        (JR/fset this :jPanel1 (let [] (JR/anon javax.swing.JPanel this {
            :jm_paint_1 (fn [jthis p_graphics] (let [ l_graphics (volatile! p_graphics)]
                (if (some? (JR/fget (JR/enclosing jthis 'MirrorSpriteImageJPanel) :result))
                    (do
                    (JR/invoke @l_graphics :jm_drawImage_6 (JR/fget (JR/enclosing jthis 'MirrorSpriteImageJPanel) :result) 0 0 (JR/invoke (JR/fget (JR/enclosing jthis 'MirrorSpriteImageJPanel) :result) :jm_getWidth_1 nil) (JR/invoke (JR/fget (JR/enclosing jthis 'MirrorSpriteImageJPanel) :result) :jm_getHeight_1 nil) nil)))))} [])))
        (JR/fset this :jPanel2 (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :imageHeightIsFrameSizeJCheckBox (JR/jvm-new javax.swing.JCheckBox))
        (JR/fset this :horizontalJCheckBox (JR/jvm-new javax.swing.JCheckBox))
        (JR/fset this :verticleJCheckBox (JR/jvm-new javax.swing.JCheckBox))
        (JR/fset this :writeOverOriginalJCheckBox (JR/jvm-new javax.swing.JCheckBox))
        (JR/fset this :generateJButton (JR/jvm-new javax.swing.JButton))
        (JR/fset this :jPanel3 (JR/jvm-new javax.swing.JPanel))
        (JR/fset this :jLabel2 (JR/jvm-new javax.swing.JLabel))
        (vreset! l_jPanel1Layout (JR/new-converted "org.jdesktop.layout.GroupLayout" (JR/fget this :jPanel1)))
        (JR/invoke (JR/fget this :jPanel1) :jm_setLayout_1 @l_jPanel1Layout)
        (JR/invoke @l_jPanel1Layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_3 0 507 java.lang.Short/MAX_VALUE))
        (JR/invoke @l_jPanel1Layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_jPanel1Layout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_3 0 230 java.lang.Short/MAX_VALUE))
        (JR/invoke (JR/fget this :imageHeightIsFrameSizeJCheckBox) :jm_setSelected_1 true)
        (JR/invoke (JR/fget this :imageHeightIsFrameSizeJCheckBox) :jm_setText_1 "Image Height Is Frame Size")
        (JR/invoke (JR/fget this :imageHeightIsFrameSizeJCheckBox) :jm_setEnabled_1 false)
        (JR/invoke (JR/fget this :imageHeightIsFrameSizeJCheckBox) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_imageHeightIsFrameSizeJCheckBoxActionPerformed_1 @l_evt)))} [])))
        (JR/invoke (JR/fget this :horizontalJCheckBox) :jm_setSelected_1 true)
        (JR/invoke (JR/fget this :horizontalJCheckBox) :jm_setText_1 "Horizontal")
        (JR/invoke (JR/fget this :horizontalJCheckBox) :jm_setEnabled_1 false)
        (JR/invoke (JR/fget this :verticleJCheckBox) :jm_setText_1 "Verticle")
        (JR/invoke (JR/fget this :verticleJCheckBox) :jm_setEnabled_1 false)
        (JR/invoke (JR/fget this :writeOverOriginalJCheckBox) :jm_setText_1 "Write Over Original")
        (JR/invoke (JR/fget this :generateJButton) :jm_setText_1 "Generate")
        (JR/invoke (JR/fget this :generateJButton) :jm_addActionListener_1 (let [] (JR/anon java.awt.event.ActionListener this {
            :jm_actionPerformed_1 (fn [jthis p_evt] (let [ l_evt (volatile! p_evt)]
                (JR/invoke jthis :jm_generateJButtonActionPerformed_1 @l_evt)))} [])))
        (vreset! l_jPanel2Layout (JR/new-converted "org.jdesktop.layout.GroupLayout" (JR/fget this :jPanel2)))
        (JR/invoke (JR/fget this :jPanel2) :jm_setLayout_1 @l_jPanel2Layout)
        (JR/invoke @l_jPanel2Layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createSequentialGroup_0) :jm_addContainerGap_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") java.lang.Short/MAX_VALUE) :jm_add_1 (JR/fget this :verticleJCheckBox)) :jm_addPreferredGap_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.LayoutStyle") "UNRELATED")) :jm_add_1 (JR/fget this :horizontalJCheckBox)) :jm_addPreferredGap_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.LayoutStyle") "RELATED")) :jm_add_1 (JR/fget this :imageHeightIsFrameSizeJCheckBox)) :jm_addPreferredGap_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.LayoutStyle") "RELATED")) :jm_add_1 (JR/fget this :writeOverOriginalJCheckBox)) :jm_addPreferredGap_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.LayoutStyle") "RELATED")) :jm_add_1 (JR/fget this :generateJButton))))
        (JR/invoke @l_jPanel2Layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createSequentialGroup_0) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_jPanel2Layout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "BASELINE")) :jm_add_4 (JR/fget this :imageHeightIsFrameSizeJCheckBox) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") java.lang.Short/MAX_VALUE) :jm_add_1 (JR/fget this :horizontalJCheckBox)) :jm_add_1 (JR/fget this :verticleJCheckBox)) :jm_add_1 (JR/fget this :writeOverOriginalJCheckBox)) :jm_add_4 (JR/fget this :generateJButton) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE") 25 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE"))) :jm_addContainerGap_0)))
        (JR/invoke (JR/fget this :jLabel2) :jm_setText_1 "Results:")
        (vreset! l_jPanel3Layout (JR/new-converted "org.jdesktop.layout.GroupLayout" (JR/fget this :jPanel3)))
        (JR/invoke (JR/fget this :jPanel3) :jm_setLayout_1 @l_jPanel3Layout)
        (JR/invoke @l_jPanel3Layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke @l_jPanel3Layout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_jPanel3Layout :jm_createSequentialGroup_0) :jm_add_1 (JR/fget this :jLabel2)) :jm_addContainerGap_2 448 java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_jPanel3Layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_jPanel3Layout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_1 (JR/fget this :jLabel2)))
        (vreset! l_layout (JR/new-converted "org.jdesktop.layout.GroupLayout" this))
        (JR/invoke this :jm_setLayout_1 @l_layout)
        (JR/invoke @l_layout :jm_setHorizontalGroup_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "TRAILING") (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_addContainerGap_0) :jm_add_4 (JR/fget this :jPanel3) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") java.lang.Short/MAX_VALUE) :jm_addContainerGap_0)) :jm_add_4 (JR/fget this :jPanel1) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") java.lang.Short/MAX_VALUE) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_add_4 (JR/fget this :jPanel2) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE")) :jm_addContainerGap_2 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") java.lang.Short/MAX_VALUE)))
        (JR/invoke @l_layout :jm_setVerticalGroup_1 (JR/invoke (JR/invoke @l_layout :jm_createParallelGroup_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "LEADING")) :jm_add_1 (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke (JR/invoke @l_layout :jm_createSequentialGroup_0) :jm_add_4 (JR/fget this :jPanel2) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE") 25 (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE")) :jm_addPreferredGap_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.LayoutStyle") "RELATED")) :jm_add_4 (JR/fget this :jPanel3) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "PREFERRED_SIZE")) :jm_addPreferredGap_1 (JR/sget (JR/converted-symbol "org.jdesktop.layout.LayoutStyle") "RELATED")) :jm_add_4 (JR/fget this :jPanel1) (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") (JR/sget (JR/converted-symbol "org.jdesktop.layout.GroupLayout") "DEFAULT_SIZE") java.lang.Short/MAX_VALUE)))))

    
(defn jm_generateJButtonActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        (JR/invoke this :jm_process_0)))
(JR/signature 'MirrorSpriteImageJPanel :jm_generateJButtonActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_generateJButtonActionPerformed_1)

    
(defn jm_imageHeightIsFrameSizeJCheckBoxActionPerformed_1 [this p_evt]
  (let [ l_evt (volatile! p_evt)]
        nil))
(JR/signature 'MirrorSpriteImageJPanel :jm_imageHeightIsFrameSizeJCheckBoxActionPerformed_1 "Ljava/awt/event/ActionEvent;" 'jm_imageHeightIsFrameSizeJCheckBoxActionPerformed_1)

    
(defn jm_getImageProcessorInput_0 [this]
  (let []
        (JR/fget this :imageProcessorInput)))

    
(defn jm_setImageProcessorInput_1 [this p_imageProcessorInput]
  (let [ l_imageProcessorInput (volatile! p_imageProcessorInput)]
        (JR/fset this :imageProcessorInput @l_imageProcessorInput)))
(JR/signature 'MirrorSpriteImageJPanel :jm_setImageProcessorInput_1 "Lorg/allbinary/media/image/ImageProcessorInput;" 'jm_setImageProcessorInput_1)



